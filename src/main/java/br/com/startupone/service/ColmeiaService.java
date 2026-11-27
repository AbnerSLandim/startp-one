
package br.com.startupone.service;

import br.com.startupone.model.Apiario;
import br.com.startupone.model.Colmeia;
import br.com.startupone.repository.ApiarioRepository;
import br.com.startupone.repository.ColmeiaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColmeiaService {

    private final ColmeiaRepository colmeiaRepository;
    private final ApiarioRepository apiarioRepository;

    public ColmeiaService(
            ColmeiaRepository colmeiaRepository,
            ApiarioRepository apiarioRepository
    ) {
        this.colmeiaRepository = colmeiaRepository;
        this.apiarioRepository = apiarioRepository;
    }

    public List<Colmeia> listarTodas() {
        return colmeiaRepository.findAll();
    }

    public Colmeia buscarPorId(Long id) {
        return colmeiaRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Colmeia não encontrada: " + id));
    }

    public Colmeia salvar(Colmeia colmeia) {

        Long apiarioId = colmeia.getApiario().getId();

        Apiario apiario = apiarioRepository.findById(apiarioId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Apiário não encontrado: " + apiarioId));

        colmeia.setApiario(apiario);

        return colmeiaRepository.save(colmeia);
    }

    public void excluir(Long id) {
        colmeiaRepository.deleteById(id);
    }
}
