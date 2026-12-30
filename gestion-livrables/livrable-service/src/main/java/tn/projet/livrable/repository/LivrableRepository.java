package tn.projet.livrable.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.projet.livrable.domain.Livrable;

public interface LivrableRepository extends JpaRepository<Livrable, Long> {
    boolean existsByTacheId(Long tacheId);
    Optional<Livrable> findByTacheId(Long tacheId);
}
