package com.senai.armazem.repository;

import com.senai.armazem.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, UUID> {
    @Query (
            value = "SELECT w.* FROM warehouse w JOIN address a ON w.address_id = a.id WHERE a.city = :city",
            nativeQuery = true
    )
    List<Warehouse> findByCityNative(@Param ("city") String city);
}
