package ma.servalog.copromanager.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import ma.servalog.copromanager.entities.Coef;

public interface CoefRepository extends JpaRepository<Coef, Long> {
    Optional<Coef> findByNom(String nom);
}
