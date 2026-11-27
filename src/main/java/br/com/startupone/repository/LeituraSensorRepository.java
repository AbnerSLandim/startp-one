
package br.com.startupone.repository;

import br.com.startupone.model.LeituraSensor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeituraSensorRepository extends JpaRepository<LeituraSensor, Long> {

    List<LeituraSensor> findAllByOrderByDataHoraDesc();

    List<LeituraSensor> findByColmeia_IdOrderByDataHoraDesc(Long colmeiaId);

    List<LeituraSensor> findTop20ByOrderByDataHoraDesc();
}
