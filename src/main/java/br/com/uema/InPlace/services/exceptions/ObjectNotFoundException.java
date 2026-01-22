package br.com.uema.InPlace.services.exceptions;

import br.com.uema.InPlace.models.Item;

public class ObjectNotFoundException extends RuntimeException {
    public ObjectNotFoundException(Long id, Class<Item> itemClass) {
        super("Object not found! Id: " + id + ", Type: " + itemClass.getSimpleName());
    }
}
