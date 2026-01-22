package br.com.uema.InPlace.controllers;

import br.com.uema.InPlace.services.LocalService;
import br.com.uema.InPlace.services.dto.LocalDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/locals")
public class LocalController {
    public final LocalService service;

    public LocalController(LocalService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<LocalDTO>> getAllLocals() {
        List<LocalDTO> obj = service.findAllDTO();
        return ResponseEntity.ok(obj);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LocalDTO> getLocalById(@PathVariable Long id) {
        LocalDTO dto = service.findByIdDTO(id);
        return ResponseEntity.ok(dto);
    }

    //TODO return URI
    /*@PostMapping
    public ResponseEntity<LocalDTO> createLocal(@RequestBody LocalDTO localDTO) {
        LocalDTO createdLocal = localService.insert(localDTO);
        return ResponseEntity.ok(createdLocal);
    }

    @PutMapping
    public ResponseEntity<LocalDTO> updateLocal(@RequestParam Long id, @RequestBody LocalDTO localDTO) {
        LocalDTO updatedLocal = localService.update(id, localDTO);
        return ResponseEntity.ok(updatedLocal);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteLocal(@RequestParam Long id) {
        localService.delete(id);
        return ResponseEntity.noContent().build();
    }*/
}
