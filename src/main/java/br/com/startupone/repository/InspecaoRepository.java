
package br.com.startupone.repository;

import br.com.startupone.model.Inspecao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InspecaoRepository extends JpaRepository<Inspecao, Long> {

    List<Inspecao> findByColmeia_IdOrderByDataInspecaoDesc(Long colmeiaId);
}
