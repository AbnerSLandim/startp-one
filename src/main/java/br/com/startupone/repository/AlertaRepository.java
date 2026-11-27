
package br.com.startupone.repository;

import br.com.startupone.model.Alerta;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {

    @EntityGraph(attributePaths = {
            "leituraSensor",
            "leituraSensor.colmeia",
            "leituraSensor.colmeia.apiario"
    })
    List<Alerta> findAllByOrderByDataHoraDesc();

    List<Alerta> findByStatusOrderByDataHoraDesc(String status);

    boolean existsByLeituraSensor_IdAndTipo(
            Long leituraSensorId,
            String tipo
    );

    long countByStatus(String status);
}
