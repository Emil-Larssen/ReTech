package com.emillarssen.retech.model;

import jakarta.persistence.*;

import java.util.List;


@Entity
@Table(name = "repaircases")
public class RepairCase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long caseId;

    protected RepairCase() {}


    public void setId(Long id) {
        this.caseId = id;
    }

    public Long getId() {
        return caseId;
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
