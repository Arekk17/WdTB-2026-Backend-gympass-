package pl.wsb.gympass.pass.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.gympass.pass.entity.PassType;

/**
 * Repozytorium rodzajów karnetów (cennik). Dziedziczy findAll, findById, save.
 */
public interface PassTypeRepository extends JpaRepository<PassType, Long> {

    // LAB 05: reguła biznesowa przy dodawaniu: nazwa rodzaju karnetu jest unikalna
    boolean existsByNameIgnoreCase(String name);
}
