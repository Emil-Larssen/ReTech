package com.emillarssen.retech.model;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "repaircaseevents")
public class RepairCaseEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "repair_case_id", nullable = false)
    private RepairCase repairCase;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private RepairCaseState newState;

    @Column
    @Enumerated(EnumType.STRING)
    private RepairCaseState previousState;

    @Column(nullable = false)
    private Instant timestamp;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "spare_part_changes", columnDefinition = "jsonb", nullable = false)
    private List<SparePartChange> sparePartChanges = new ArrayList<>();

    protected RepairCaseEvent() {}

    public RepairCaseEvent(RepairCase repairCase, RepairCaseState status, Employee employee) {
        this(repairCase, null, status, employee);
    }

    public RepairCaseEvent(RepairCase repairCase, RepairCaseState previousState, RepairCaseState status , Employee employee) {
        this.repairCase = repairCase;
        this.previousState = previousState;
        this.newState = status;
        this.employee = employee;
        this.timestamp = Instant.now();
    }

    public @Nullable Object getId() {
        return id;
    }

    public Employee getEmployee() {
        return employee;
    }

    public @Nullable Object getPreviousState() {
        return previousState;
    }

    public RepairCaseState getNewState() {
        return newState;
    }

    public @Nullable Object getTimeStamp() {
        return timestamp;
    }

    public String getFormattedTimestamp() {
        return DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
                .withZone(ZoneId.of("Europe/Copenhagen"))
                .format(timestamp);
    }
}
