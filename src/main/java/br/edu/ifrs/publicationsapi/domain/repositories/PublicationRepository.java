package br.edu.ifrs.publicationsapi.domain.repositories;

import br.edu.ifrs.publicationsapi.domain.models.Publication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PublicationRepository extends JpaRepository<Publication, String> {
}
