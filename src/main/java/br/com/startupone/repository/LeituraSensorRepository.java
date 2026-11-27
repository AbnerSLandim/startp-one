
package br.com.startupone.repository;

import br.com.startupone.model.LeituraSensor;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeituraSensorRepository extends JpaRepository<LeituraSensor, Long> {

    List<LeituraSensor> findAllByOrderByDataHoraDesc();

    List<LeituraSensor> findByColmeia_IdOrderByDataHoraDesc(Long colmeiaId);

    @EntityGraph(attributePaths = "colmeia")
    List<LeituraSensor> findTop20ByOrderByDataHoraDesc();

    @EntityGraph(attributePaths = "colmeia")
    List<LeituraSensor> findTop20ByColmeia_IdOrderByDataHoraDesc(Long colmeiaId);
}
