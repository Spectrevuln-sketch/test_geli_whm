package com.geli.warehouse_management.service.impl;

import com.geli.warehouse_management.dto.VariantOAS;
import com.geli.warehouse_management.entity.Item;
import com.geli.warehouse_management.entity.Variant;
import com.geli.warehouse_management.repository.ItemRepository;
import com.geli.warehouse_management.repository.VariantRepository;
import com.geli.warehouse_management.service.VariantService;
import jakarta.validation.ValidationException;
import org.springframework.stereotype.Service;

@Service
public class VariantServiceImpl implements VariantService {

    public final VariantRepository variantRepository;
    private final ItemRepository itemRepository;

    public VariantServiceImpl(VariantRepository variantRepository, ItemRepository itemRepository){
        this.itemRepository = itemRepository;
        this.variantRepository = variantRepository;
    }

    @Override
    public VariantOAS.ResponseData createVariant (Long itemId, VariantOAS.Request request) {

        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ValidationException("Item not found"));

        Variant variant = new Variant();
        variant.setName(request.getName());
        variant.setPrice(request.getPrice());
        variant.setStock(request.getStock());
        variant.setItem(item);

        Variant saved = variantRepository.save(variant);

        VariantOAS.ResponseData data = new VariantOAS.ResponseData();
        data.setId(saved.getId());
        data.setName(saved.getName());
        data.setPrice(saved.getPrice());
        data.setStock(saved.getStock());

        return data;
    }
}
