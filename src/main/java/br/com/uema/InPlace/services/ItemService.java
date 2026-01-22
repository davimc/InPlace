package br.com.uema.InPlace.services;

import br.com.uema.InPlace.models.Item;
import br.com.uema.InPlace.repositories.ItemRepository;
import br.com.uema.InPlace.services.dto.ItemDTO;
import br.com.uema.InPlace.services.exceptions.ObjectNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    protected Item findObj(Long id) {
        return itemRepository.findById(id).orElseThrow(()-> new ObjectNotFoundException(id, Item.class));
    }

    public ItemDTO findByIdDTO(Long id) {
        return new ItemDTO(findObj(id));
    }

    public List<ItemDTO> findAllDTO() {
        List<Item> items = itemRepository.findAll();
        return items.stream().map(ItemDTO::new).toList();
    }


    /* TODO criar dtos de inserção e atualização se necessário */
    /*public ItemDTO insert(ItemDTO itemDTO) {
        Item item = new Item();
        item.setName(itemDTO.name());
        item.setDescription(itemDTO.description());
        // Assuming you have a method to fetch Local by id
        // Local local = localService.findById(itemDTO.localId());
        // item.setLocal(local);
        Item savedItem = itemRepository.save(item);
        return new ItemDTO(savedItem);
    }

    public ItemDTO update(Long id, ItemDTO itemDTO) {
        Item item = findObj(id);
        item.setName(itemDTO.name());
        item.setDescription(itemDTO.description());
        // Assuming you have a method to fetch Local by id
        // Local local = localService.findById(itemDTO.localId());
        // item.setLocal(local);
        Item updatedItem = itemRepository.save(item);
        return new ItemDTO(updatedItem);
    }

    public void delete(Long id) {
        Item item = findObj(id);
        itemRepository.delete(item);
    }*/
}
