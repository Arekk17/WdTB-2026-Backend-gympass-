package pl.wsb.gympass.pass.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.gympass.pass.dto.PassTypeRequestDTO;
import pl.wsb.gympass.pass.dto.PassTypeResponseDTO;
import pl.wsb.gympass.pass.entity.PassKind;
import pl.wsb.gympass.pass.entity.PassType;
import pl.wsb.gympass.pass.repository.PassTypeRepository;

import java.util.List;

/**
 * Serwis cennika karnetów. Kontroler woła tylko serwis, serwis woła repozytorium i mapuje encje na DTO.
 * Domyślnie transakcje tylko do odczytu; zapis w metodzie z własnym @Transactional.
 */
@Service
@Transactional(readOnly = true)
public class PassTypeService {

    private final PassTypeRepository passTypes;

    public PassTypeService(PassTypeRepository passTypes) {
        this.passTypes = passTypes;
    }

    // GET /api/pass-types: cały cennik
    public List<PassTypeResponseDTO> all() {
        return passTypes.findAll().stream().map(PassTypeResponseDTO::from).toList();
    }

    // GET /api/pass-types/{id}: jedna pozycja cennika; brak → 404
    public PassTypeResponseDTO byId(Long id) {
        return passTypes.findById(id).map(PassTypeResponseDTO::from).orElseThrow(() -> new PassTypeNotFoundException(id));
    }

    // POST /api/pass-types: nowy rodzaj karnetu; reguły biznesowe → 409
    @Transactional
    public PassTypeResponseDTO create(PassTypeRequestDTO request) {
        String name = request.getName().trim();
        if (passTypes.existsByNameIgnoreCase(name)) {
            throw new PassTypeNameTakenException(name);
        }
        Integer durationDays = null;
        Integer entryLimit = null;
        if (request.getKind() == PassKind.TIME) {
            if (request.getDurationDays() == null) {
                throw new InvalidPassTypeException("Karnet czasowy (TIME) wymaga liczby dni (durationDays)");
            }
            durationDays = request.getDurationDays();
        } else {
            if (request.getEntryLimit() == null) {
                throw new InvalidPassTypeException("Karnet na wejścia (ENTRIES) wymaga limitu wejść (entryLimit)");
            }
            entryLimit = request.getEntryLimit();
        }
        PassType saved = passTypes.save(new PassType(name, request.getKind(), request.getPrice(), durationDays, entryLimit));
        return PassTypeResponseDTO.from(saved);
    }
}
