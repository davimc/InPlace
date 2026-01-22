package br.com.uema.InPlace.controllers;

import br.com.uema.InPlace.services.ItemService;
import br.com.uema.InPlace.services.dto.ItemDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {
    public final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public ResponseEntity<List<ItemDTO>> getAllItems() {
        List<ItemDTO> items = itemService.findAllDTO();
        return ResponseEntity.ok(items);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemDTO> getItemById(@PathVariable Long id) {
        ItemDTO item = itemService.findByIdDTO(id);
        return ResponseEntity.ok(item);
    }

    //TODO return URI
    /*@PostMapping
    public ResponseEntity<ItemDTO> createItem(@RequestBody ItemDTO itemDTO) {
        ItemDTO createdItem = itemService.insert(itemDTO);
        return ResponseEntity.ok(createdItem);
    }

    @PutMapping
    public ResponseEntity<ItemDTO> updateItem(@RequestParam Long id, @RequestBody ItemDTO itemDTO) {
        ItemDTO updatedItem = itemService.update(id, itemDTO);
        return ResponseEntity.ok(updatedItem);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteItem(@RequestParam Long id) {
        itemService.delete(id);
        return ResponseEntity.noContent().build();
    }*/
}
