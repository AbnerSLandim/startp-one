
package br.com.startupone.service;

import br.com.startupone.model.Colmeia;
import br.com.startupone.model.Inspecao;
import br.com.startupone.repository.ColmeiaRepository;
import br.com.startupone.repository.InspecaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InspecaoService {

    private final InspecaoRepository inspecaoRepository;
    private final ColmeiaRepository colmeiaRepository;

    public InspecaoService(
            InspecaoRepository inspecaoRepository,
            ColmeiaRepository colmeiaRepository
    ) {
        this.inspecaoRepository = inspecaoRepository;
        this.colmeiaRepository = colmeiaRepository;
    }

    public List<Inspecao> listarTodas() {
        return inspecaoRepository.findAll();
    }

    public List<Inspecao> listarPorColmeia(Long colmeiaId) {
        return inspecaoRepository
                .findByColmeia_IdOrderByDataInspecaoDesc(colmeiaId);
    }

    public Inspecao buscarPorId(Long id) {
        return inspecaoRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Inspeção não encontrada: " + id
                        ));
    }

    public Inspecao salvar(Inspecao inspecao) {

        Long colmeiaId = inspecao.getColmeia().getId();

        Colmeia colmeia = colmeiaRepository.findById(colmeiaId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Colmeia não encontrada: " + colmeiaId
                        ));

        inspecao.setColmeia(colmeia);

        return inspecaoRepository.save(inspecao);
    }

    public void excluir(Long id) {
        inspecaoRepository.deleteById(id);
    }
}
