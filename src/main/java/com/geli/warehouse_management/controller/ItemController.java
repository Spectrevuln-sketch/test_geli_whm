package com.geli.warehouse_management.controller;

import com.geli.warehouse_management.dto.ItemOAS;
import com.geli.warehouse_management.dto.VariantOAS;
import com.geli.warehouse_management.dto.general.GeneralResponseOAS;
import com.geli.warehouse_management.service.ItemService;
import com.geli.warehouse_management.service.VariantService;
import com.geli.warehouse_management.utility.ResponseUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {
    private final ItemService itemService;
    private final VariantService variantService;

    public ItemController(ItemService itemService, VariantService variantService){
        this.variantService = variantService;
        this.itemService = itemService;
    }

    @PostMapping
    public ResponseEntity<GeneralResponseOAS<ItemOAS.ResponseData>> create(@RequestBody ItemOAS.Request request) {
        ItemOAS.ResponseData data = itemService.createItem(request);
        return ResponseUtil.success(data);
    }

    @GetMapping
    public ResponseEntity<GeneralResponseOAS<List<ItemOAS.ResponseData>>> getAll() {
        List<ItemOAS.ResponseData> data = itemService.getItems();
        return ResponseUtil.success(data);
    }

    @PostMapping("/{itemId}/variants")
    public ResponseEntity<GeneralResponseOAS<VariantOAS.ResponseData>> createVariant(
            @PathVariable Long itemId,
            @RequestBody VariantOAS.Request request) {

        VariantOAS.ResponseData data =
                variantService.createVariant(itemId, request);

        return ResponseUtil.success(data);
    }




}
