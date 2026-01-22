package br.com.uema.InPlace.services;

import br.com.uema.InPlace.models.Local;
import br.com.uema.InPlace.repositories.LocalRepository;
import br.com.uema.InPlace.services.dto.LocalDTO;
import br.com.uema.InPlace.services.exceptions.ObjectNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocalService {

    private final LocalRepository repository;

    public LocalService(LocalRepository repository) {
        this.repository = repository;
    }

    protected Local findObj(Long id) {
        return repository.findById(id).orElseThrow(()-> new ObjectNotFoundException(id, Local.class));
    }

    public LocalDTO findByIdDTO(Long id) {
        return new LocalDTO(findObj(id));
    }

    public List<LocalDTO> findAllDTO() {
        List<Local> obj = repository.findAll();
        return obj.stream().map(LocalDTO::new).toList();
    }


    /* TODO criar dtos de inserção e atualização se necessário */
    /*public LocalDTO insert(LocalDTO itemDTO) {
        Local item = new Local();
        item.setName(itemDTO.name());
        item.setDescription(itemDTO.description());
        // Assuming you have a method to fetch Local by id
        // Local local = localService.findById(itemDTO.localId());
        // item.setLocal(local);
        Local savedLocal = itemRepository.save(item);
        return new LocalDTO(savedLocal);
    }

    public LocalDTO update(Long id, LocalDTO itemDTO) {
        Local item = findObj(id);
        item.setName(itemDTO.name());
        item.setDescription(itemDTO.description());
        // Assuming you have a method to fetch Local by id
        // Local local = localService.findById(itemDTO.localId());
        // item.setLocal(local);
        Local updatedLocal = itemRepository.save(item);
        return new LocalDTO(updatedLocal);
    }

    public void delete(Long id) {
        Local item = findObj(id);
        itemRepository.delete(item);
    }*/
}
