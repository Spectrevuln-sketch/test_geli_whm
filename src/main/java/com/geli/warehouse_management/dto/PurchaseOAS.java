package com.geli.warehouse_management.dto;

import com.geli.warehouse_management.dto.general.GeneralResponseOAS;

public class PurchaseOAS {
    public static class Request {
        private Long variantId;
        private Integer quantity;

        public Request() {}

        public Long getVariantId() { return variantId; }
        public void setVariantId(Long variantId) { this.variantId = variantId; }

        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }

    public static class Response extends GeneralResponseOAS<Void> {
    }
}
