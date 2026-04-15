package com.geli.warehouse_management.service;

import com.geli.warehouse_management.dto.PurchaseOAS;
import jakarta.transaction.Transactional;

public interface PurchaseService {
    @Transactional
    void purchase(PurchaseOAS.Request request);
}
