package com.geli.warehouse_management.service.impl;

import com.geli.warehouse_management.dto.ItemOAS;
import com.geli.warehouse_management.entity.Item;
import com.geli.warehouse_management.repository.ItemRepository;
import com.geli.warehouse_management.service.ItemService;
import com.geli.warehouse_management.utility.BasicUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;

    public ItemServiceImpl(ItemRepository itemRepository){
        this.itemRepository = itemRepository;
    }

    @Override
    public ItemOAS.ResponseData createItem(ItemOAS.Request request) {

        Item item = new Item();
        item.setName(request.getName());
        item.setDescription(request.getDescription());

        Item saved = itemRepository.save(item);

        return BasicUtil.mapToDto(saved, ItemOAS.ResponseData.class);
    }

    @Override
    public List<ItemOAS.ResponseData> getItems(){
        return itemRepository.findAll()
                .stream()
                .map(ItemOAS::toResponse)
                .toList();
    }
}
