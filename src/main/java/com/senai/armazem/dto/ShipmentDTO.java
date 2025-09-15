package com.senai.armazem.dto;

public class ShipmentDTO {
    private String status;

    public ShipmentDTO() {
    }

    public ShipmentDTO(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
