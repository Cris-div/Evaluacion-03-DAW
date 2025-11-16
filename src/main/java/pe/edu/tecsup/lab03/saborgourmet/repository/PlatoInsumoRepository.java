package pe.edu.tecsup.lab03.saborgourmet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.lab03.saborgourmet.entity.Plato;
import pe.edu.tecsup.lab03.saborgourmet.entity.PlatoInsumo;

import java.util.List;

public interface PlatoInsumoRepository extends JpaRepository<PlatoInsumo, Long> {
    List<PlatoInsumo> findByPlato(Plato plato);
}
