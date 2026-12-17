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

        validateTransition(newState, employee);

        events.add(new RepairCaseEvent(this, status, newState, employee));

        this.status = newState;
    }

    private void validateTransition(RepairCaseState newState, Employee employee) {

        switch (status) {

            case REGISTERED -> {
                if (newState != RepairCaseState.BEING_INSPECTED) {
                    throw new IllegalStateException("Invalid state transition");
                }

                if (!employee.getRoles().contains(Role.TECHNICIAN)) {
                    throw new IllegalStateException("Technician role required");
                }
            }

            case BEING_INSPECTED -> {
                if (newState != RepairCaseState.AWAITING_REPAIR_APPROVAL && newState != RepairCaseState.CANNOT_BE_REPAIRED) {
                    throw new IllegalStateException("Invalid state transition");
                }

                if (!employee.getRoles().contains(Role.TECHNICIAN)) {
                    throw new IllegalStateException("Technician role required");
                }
            }

            case AWAITING_REPAIR_APPROVAL -> {
                if (newState != RepairCaseState.QUEUED_FOR_REPAIR && newState != RepairCaseState.AWAITING_PICKUP_BY_CUSTOMER) {
                    throw new IllegalStateException("Invalid state transition");
                }

                if (!employee.getRoles().contains(Role.CLERK)) {
                    throw new IllegalStateException("Clerk role required");
                }
            }

            case QUEUED_FOR_REPAIR -> {
                if (newState != RepairCaseState.BEING_REPAIRED) {
                    throw new IllegalStateException("Invalid state transition");
                }

                if (!employee.getRoles().contains(Role.TECHNICIAN)) {
                    throw new IllegalStateException("Clerk role required");
                }
            }

            case BEING_REPAIRED -> {
                if (newState != RepairCaseState.AWAITING_TESTING) {
                    throw new IllegalStateException("Invalid state transition");
                }

                if (!employee.getRoles().contains(Role.TECHNICIAN)) {
                    throw new IllegalStateException("Clerk role required");
                }
            }

            case AWAITING_TESTING -> {
                if (newState != RepairCaseState.AWAITING_PICKUP_BY_CUSTOMER && newState != RepairCaseState.BEING_INSPECTED) {
                    throw new IllegalStateException("Invalid state transition");
                }

                if (!employee.getRoles().contains(Role.TECHNICIAN)) {
                    throw new IllegalStateException("Clerk role required");
                }
            }

            case AWAITING_PICKUP_BY_CUSTOMER -> {
                if (newState != RepairCaseState.RETURNED_TO_CUSTOMER) {
                    throw new IllegalStateException("Invalid state transition");
                }

                if (!employee.getRoles().contains(Role.CLERK)) {
                    throw new IllegalStateException("Clerk role required");
                }
            }

            case CANNOT_BE_REPAIRED -> {
                if (newState != RepairCaseState.AWAITING_PICKUP_BY_CUSTOMER && newState != RepairCaseState.SENT_TO_RECYCLING) {
                    throw new IllegalStateException("Invalid state transition");
                }

                if (!employee.getRoles().contains(Role.CLERK)) {
                    throw new IllegalStateException("Clerk role required");
                }
            }

            default -> throw new IllegalStateException("Invalid state transition");
        }
    }
}
