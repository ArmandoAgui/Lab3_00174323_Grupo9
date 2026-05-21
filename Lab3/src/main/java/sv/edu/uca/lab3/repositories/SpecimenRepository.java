package sv.edu.uca.lab3.repositories;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import sv.edu.uca.lab3.domain.entities.Specimen;

public interface SpecimenRepository extends JpaRepository<Specimen, UUID> {
}
