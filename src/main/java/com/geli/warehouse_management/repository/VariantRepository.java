package com.geli.warehouse_management.repository;

import com.geli.warehouse_management.entity.Variant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VariantRepository extends JpaRepository<Variant, Long> {
}