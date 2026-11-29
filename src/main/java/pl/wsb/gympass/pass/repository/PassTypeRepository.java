package pl.wsb.gympass.pass.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.gympass.pass.entity.PassType;

/**
 * Repozytorium rodzajów karnetów (cennik). Bez własnych metod: dziedziczy findAll, findById, save.
 */
public interface PassTypeRepository extends JpaRepository<PassType, Long> {
}
