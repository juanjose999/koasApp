package com.koasApp.application;

import com.koasApp.domain.model.Items;
import com.koasApp.domain.repositories.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public Items save(Items item) {
        return itemRepository.save(item);
    }

    public Optional<Items> findById(Long id) {
        return itemRepository.findById(id);
    }

    public List<Items> findAll() {
        return itemRepository.findAll();
    }

    public Boolean deleteById(Long id) {
        Optional<Items> item = itemRepository.findById(id);
        if(item.isEmpty()){
            return false;
        }
        itemRepository.deleteById(id);
        return true;
    }



}
