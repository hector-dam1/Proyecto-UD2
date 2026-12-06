package es.proyectoud2.api.repository;
import es.proyectoud2.api.entity.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MascotaRepository extends JpaRepository<Mascota,Integer> {}