package br.com.uema.InPlace.services;

import br.com.uema.InPlace.models.Tag;
import br.com.uema.InPlace.repositories.TagRepository;
import br.com.uema.InPlace.services.dto.TagDTO;
import br.com.uema.InPlace.services.exceptions.ObjectNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagService {

    private final TagRepository repository;

    public TagService(TagRepository repository) {
        this.repository = repository;
    }

    protected Tag findObj(Long id) {
        return repository.findById(id).orElseThrow(()-> new ObjectNotFoundException(id, Tag.class));
    }

    public TagDTO findByIdDTO(Long id) {
        return new TagDTO(findObj(id));
    }

    public List<TagDTO> findAllDTO() {
        List<Tag> obj = repository.findAll();
        return obj.stream().map(TagDTO::new).toList();
    }


    /* TODO criar dtos de inserção e atualização se necessário */
    /*public TagDTO insert(TagDTO itemDTO) {
        Tag item = new Tag();
        item.setName(itemDTO.name());
        item.setDescription(itemDTO.description());
        // Assuming you have a method to fetch Local by id
        // Local local = localService.findById(itemDTO.localId());
        // item.setLocal(local);
        Tag savedTag = itemRepository.save(item);
        return new TagDTO(savedTag);
    }

    public TagDTO update(Long id, TagDTO itemDTO) {
        Tag item = findObj(id);
        item.setName(itemDTO.name());
        item.setDescription(itemDTO.description());
        // Assuming you have a method to fetch Local by id
        // Local local = localService.findById(itemDTO.localId());
        // item.setLocal(local);
        Tag updatedTag = itemRepository.save(item);
        return new TagDTO(updatedTag);
    }

    public void delete(Long id) {
        Tag item = findObj(id);
        itemRepository.delete(item);
    }*/
}
