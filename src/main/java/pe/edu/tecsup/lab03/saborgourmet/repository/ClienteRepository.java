package pe.edu.tecsup.lab03.saborgourmet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.lab03.saborgourmet.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {}
