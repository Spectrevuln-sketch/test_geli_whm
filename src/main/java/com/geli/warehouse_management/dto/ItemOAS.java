package com.geli.warehouse_management.dto;

import com.geli.warehouse_management.dto.general.GeneralResponseOAS;
import com.geli.warehouse_management.entity.Item;

import java.util.List;

public class ItemOAS {

    public static class Request {
        private String name;
        private String description;

        public Request() {}

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    public static class ResponseData {
        private Long id;
        private String name;
        private String description;

        public ResponseData() {}

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    public static class Response extends GeneralResponseOAS<ResponseData> {
    }

    public static ResponseData toResponse(Item item) {
        ResponseData data = new ResponseData();
        data.setId(item.getId());
        data.setName(item.getName());
        data.setDescription(item.getDescription());
        return data;
    }

}
