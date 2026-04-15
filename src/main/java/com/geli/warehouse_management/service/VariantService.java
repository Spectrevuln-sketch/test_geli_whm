package com.geli.warehouse_management.service;

import com.geli.warehouse_management.dto.VariantOAS;

public interface VariantService {
    VariantOAS.ResponseData createVariant(Long itemId, VariantOAS.Request request);
}
