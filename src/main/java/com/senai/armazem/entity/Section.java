package com.senai.armazem.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "section")
public class Section {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO,generator = "UUID")
    @Column(nullable = false,updatable = false)
    private UUID id;
    @Column(nullable = false)
    private String code;
    @Column(nullable = false)
    private Warehouse warehouse_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    public Section() {
    }

    public Section(UUID id, String code, Warehouse warehouse_id) {
        this.id = id;
        this.code = code;
        this.warehouse_id = warehouse_id;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Warehouse getWarehouse_id() {
        return warehouse_id;
    }

    public void setWarehouse_id(Warehouse warehouse_id) {
        this.warehouse_id = warehouse_id;
    }
}
