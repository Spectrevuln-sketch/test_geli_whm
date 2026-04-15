package com.geli.warehouse_management.controller;

import com.geli.warehouse_management.dto.PurchaseOAS;
import com.geli.warehouse_management.dto.general.GeneralResponseOAS;
import com.geli.warehouse_management.service.PurchaseService;
import com.geli.warehouse_management.utility.Constant;
import com.geli.warehouse_management.utility.ResponseUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {
    private final PurchaseService purchaseService;

    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @PostMapping
    public ResponseEntity<GeneralResponseOAS<Object>> purchase(@RequestBody PurchaseOAS.Request request){
        purchaseService.purchase(request);
        return  ResponseUtil.success();
    }
}
