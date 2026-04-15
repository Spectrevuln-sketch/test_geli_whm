package com.geli.warehouse_management.repository;

import com.geli.warehouse_management.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
