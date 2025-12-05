package ma.servalog.copromanager.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import ma.servalog.copromanager.entities.Coef;

public interface CoefRepository extends JpaRepository<Coef, Long> {

    /*
     * @Query("""
     * SELECT c FROM Coef c
     * WHERE c.typeCoef = :typeCoef AND
     * c.nom = :nom
     * """)
     * Optional<Coef> findByNomAndTypeCoef(String nom, String typeCoef);
     */

    Optional<Coef> findByNom(String nom);

}
