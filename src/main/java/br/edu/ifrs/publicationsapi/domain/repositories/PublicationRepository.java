package br.edu.ifrs.publicationsapi.domain.repositories;

import br.edu.ifrs.publicationsapi.domain.models.Publication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PublicationRepository extends JpaRepository<Publication, String> {

   Optional<Publication> findByDoi(String doi);

   List<Publication> findByYear(int year);
}
