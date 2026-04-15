package com.geli.warehouse_management.service;

import com.geli.warehouse_management.dto.ItemOAS;

import java.util.List;

public interface ItemService {
    ItemOAS.ResponseData createItem(ItemOAS.Request responseData);
    List<ItemOAS.ResponseData> getItems();
}
