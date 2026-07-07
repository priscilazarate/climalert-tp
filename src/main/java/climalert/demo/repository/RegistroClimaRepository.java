package climalert.demo.repository;

import climalert.demo.model.RegistroClima;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroClimaRepository extends JpaRepository<RegistroClima, Long> {
    RegistroClima findTopByOrderByFechaConsultaDesc();
}
