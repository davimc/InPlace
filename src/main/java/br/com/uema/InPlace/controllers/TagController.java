package br.com.uema.InPlace.controllers;

import br.com.uema.InPlace.services.TagService;
import br.com.uema.InPlace.services.dto.TagDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tags")
public class TagController {
    public final TagService service;

    public TagController(TagService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<TagDTO>> getAllTags() {
        List<TagDTO> obj = service.findAllDTO();
        return ResponseEntity.ok(obj);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TagDTO> getTagById(@PathVariable Long id) {
        TagDTO dto = service.findByIdDTO(id);
        return ResponseEntity.ok(dto);
    }

    //TODO return URI
    /*@PostMapping
    public ResponseEntity<TagDTO> createTag(@RequestBody TagDTO tagDTO) {
        TagDTO createdTag = tagService.insert(tagDTO);
        return ResponseEntity.ok(createdTag);
    }

    @PutMapping
    public ResponseEntity<TagDTO> updateTag(@RequestParam Long id, @RequestBody TagDTO tagDTO) {
        TagDTO updatedTag = tagService.update(id, tagDTO);
        return ResponseEntity.ok(updatedTag);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteTag(@RequestParam Long id) {
        tagService.delete(id);
        return ResponseEntity.noContent().build();
    }*/
}
