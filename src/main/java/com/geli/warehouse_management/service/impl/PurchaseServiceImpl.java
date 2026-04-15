package com.geli.warehouse_management.service.impl;

import com.geli.warehouse_management.dto.PurchaseOAS;
import com.geli.warehouse_management.entity.Variant;
import com.geli.warehouse_management.exception.BusinessException;
import com.geli.warehouse_management.repository.VariantRepository;
import com.geli.warehouse_management.service.PurchaseService;
import jakarta.transaction.Transactional;
import jakarta.validation.ValidationException;
import org.springframework.stereotype.Service;

@Service
public class PurchaseServiceImpl implements PurchaseService {
    private final VariantRepository variantRepository;

    public PurchaseServiceImpl(VariantRepository variantRepository) {
        this.variantRepository = variantRepository;
    }



    @Transactional
    @Override
    public void purchase(PurchaseOAS.Request request) {

        Variant variant = variantRepository.findById(request.getVariantId())
                .orElseThrow(() -> new BusinessException("Variant not found"));

        if (variant.getStock() < request.getQuantity()) {
            throw new BusinessException("Stock not enough");
        }

        variant.setStock(variant.getStock() - request.getQuantity());
    }


}
