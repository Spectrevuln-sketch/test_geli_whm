package com.geli.warehouse_management.dto;

import com.geli.warehouse_management.dto.general.GeneralResponseOAS;

import java.math.BigDecimal;

public class VariantOAS {
    public static class Request {
        private String name;
        private BigDecimal price;
        private Integer stock;

        public Request() {}

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }

        public Integer getStock() { return stock; }
        public void setStock(Integer stock) { this.stock = stock; }
    }

    public static class ResponseData {
        private Long id;
        private String name;
        private BigDecimal price;
        private Integer stock;

        public ResponseData() {}

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }

        public Integer getStock() { return stock; }
        public void setStock(Integer stock) { this.stock = stock; }
    }

    public static class Response extends GeneralResponseOAS<ResponseData> {
    }
}
