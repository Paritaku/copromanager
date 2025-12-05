package ma.servalog.copromanager.services;

import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import ma.servalog.copromanager.entities.Coef;
import ma.servalog.copromanager.enums.TypeCoef;
import ma.servalog.copromanager.repositories.CoefRepository;

@Service
@RequiredArgsConstructor
public class CoefService {
    private final CoefRepository coefRepository;

    private static final String COEF_USAGE_DEFAULT_NAME = "COEF_USAGE_DEFAULT";

    private static final String COEF_ETAGE_DEFAULT_NAME = "COEF_ETAGE_DEFAULT";

    public Coef saveCoef(Coef coef) {
        return coefRepository.save(coef);
    }

    public Coef findCoefByTypeAndName(String nom, TypeCoef typeCoef) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom du coefficient est invalide");
        }

        String defaultName = switch (typeCoef) {
            case USAGE -> COEF_USAGE_DEFAULT_NAME;
            case ETAGE -> COEF_ETAGE_DEFAULT_NAME;
            case TANTIEME -> "TANTIEME";
        };

        return coefRepository.findByNom(nom)
                .or(() -> coefRepository.findByNom(defaultName))
                .orElseThrow(() -> new NoSuchElementException("Aucun coefficient ne correspond à ce nom " + nom));
    };

    public void deleteCoef(Long id) {
        if (id == null || !coefRepository.existsById(id)) {
            throw new IllegalArgumentException("L'id du coefficient à supprimer est invalide");
        }
        coefRepository.deleteById(id);
    }
}
