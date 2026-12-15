package com.emillarssen.retech.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "repaircases")
public class RepairCase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String manufacturer;

    @Column
    private String model;

    @Column
    private String serialNumber;

    @Column
    private String faultDescription;

    @Enumerated(EnumType.STRING)
    @Column
    private RepairCaseState status;

    @ManyToOne(optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @OneToMany(mappedBy = "repairCase", cascade = CascadeType.ALL)
    @OrderBy("timeStamp ASC, id ASC")
    private List<RepairCaseEvent> events = new ArrayList<>();


    protected RepairCase() {}

    public RepairCase(Customer customer, String manufacturer, String model, String serialNumber, String faultDescription, Employee employee) {
        this.manufacturer = manufacturer;
        this.model = model;
        this.serialNumber = serialNumber;
        this.faultDescription = faultDescription;
        this.status = RepairCaseState.REGISTERED;
        this.customer = customer;
        RepairCaseEvent repairCaseEvent = new RepairCaseEvent(this, status, employee);
        this.events.add(repairCaseEvent);

    }

    public Long getId() {
        return id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getFaultDescription() {
        return faultDescription;
    }

    public RepairCaseState getState() {
        return status;
    }

    public List<RepairCaseEvent> getEvents() {
        return events;
    }

    public void transitionTo(RepairCaseState newState, Employee employee) {

        if (status != RepairCaseState.REGISTERED
                || newState != RepairCaseState.BEING_INSPECTED) {
            throw new IllegalStateException("Invalid state transition");
        }

        if (!employee.getRoles().contains(Role.TECHNICIAN)) {
            throw new IllegalStateException("Clerk cannot perform this transition");
        }

        events.add(new RepairCaseEvent(this, status, newState, employee));

        this.status = newState;
    }
}
