package br.com.uema.InPlace.services.dto;

import br.com.uema.InPlace.models.Tag;

public record TagDTO(Long id, String name, String color) {


    public TagDTO(Tag obj) {
        this(obj.getId(), obj.getName(), obj.getColor());}
}
