package br.com.uema.InPlace.repositories;

import br.com.uema.InPlace.models.Local;
import br.com.uema.InPlace.models.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocalRepository extends JpaRepository<Local, Long> {
}
