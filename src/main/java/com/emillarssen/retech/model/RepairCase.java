package com.emillarssen.retech.model;

import jakarta.persistence.*;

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


    protected RepairCase() {}

    public RepairCase(Customer customer, String manufacturer, String model, String serialNumber, String faultDescription) {
        this.manufacturer = manufacturer;
        this.model = model;
        this.serialNumber = serialNumber;
        this.faultDescription = faultDescription;
        this.status = RepairCaseState.REGISTERED;
        this.customer = customer;
    }

    public Long getId() {
        return id;
    }

    public String getManufacturer() {
        return "";
    }

    public String getModel() {
        return "";
    }

    public String getSerialNumber() {
        return "";
    }

    public Class<Object> getCustomer() {
        return null;
    }

    public String getFaultDescription() {
        return "";
    }

    public short getState() {
        return 0;
    }

    public List<RepairCaseEvent> getEvents() {
        return null;
    }
}
