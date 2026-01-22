package br.com.uema.InPlace.repositories;

import br.com.uema.InPlace.models.Item;
import br.com.uema.InPlace.models.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
}
