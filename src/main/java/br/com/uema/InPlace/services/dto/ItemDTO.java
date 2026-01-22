package br.com.uema.InPlace.services.dto;

import br.com.uema.InPlace.models.Item;

public record ItemDTO (Long id, String name, String description, String localName) {


    public ItemDTO(Item obj) {
        this(obj.getId(), obj.getName(), obj.getDescription(), obj.getLocal().getName());
    }
}
