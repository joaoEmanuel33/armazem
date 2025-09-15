package com.senai.armazem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "shipment_prducts")
public class Shipment_products {
    @Column(nullable = false)
    private Product product_id;
    @Column(nullable = false)
    private Shipment shipment_id;

    public Shipment_products() {
    }

    public Shipment_products(Product product_id, Shipment shipment_id) {
        this.product_id = product_id;
        this.shipment_id = shipment_id;
    }

    public Product getProduct_id() {
        return product_id;
    }

    public void setProduct_id(Product product_id) {
        this.product_id = product_id;
    }

    public Shipment getShipment_id() {
        return shipment_id;
    }

    public void setShipment_id(Shipment shipment_id) {
        this.shipment_id = shipment_id;
    }
}
