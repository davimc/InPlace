package br.com.uema.InPlace.services.dto;

import br.com.uema.InPlace.models.Local;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public record LocalDTO(Long id, String name, String parentName, Set<String> localsNames) {


    public LocalDTO(Local obj) {
        this(obj.getId(), obj.getName(), Optional.ofNullable(obj.getParent())
                .map(Local::getName)
                .orElse(""), obj.getLocals().stream().map(Local::getName).collect(Collectors.toSet()));}
}
