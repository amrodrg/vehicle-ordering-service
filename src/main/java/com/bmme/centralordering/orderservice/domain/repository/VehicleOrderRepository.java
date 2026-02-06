package com.bmme.centralordering.orderservice.domain.repository;

import com.bmme.centralordering.orderservice.domain.entity.VehicleOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleOrderRepository extends JpaRepository<VehicleOrder, String> {
}
