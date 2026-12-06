package es.proyectoud2.api.repository;
import es.proyectoud2.api.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository extends JpaRepository<Cliente,Integer> {}