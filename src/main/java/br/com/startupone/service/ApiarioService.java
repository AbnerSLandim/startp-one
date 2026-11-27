
package br.com.startupone.service;

import br.com.startupone.model.Apiario;
import br.com.startupone.repository.ApiarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ApiarioService {

    private final ApiarioRepository repository;

    public ApiarioService(ApiarioRepository repository) {
        this.repository = repository;
    }

    public List<Apiario> listarTodos() {
        return repository.findAll();
    }

    public Apiario buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Apiário não encontrado: " + id
                ));
    }

    public Apiario salvar(Apiario apiario) {
        if (apiario.getDataCadastro() == null) {
            apiario.setDataCadastro(LocalDate.now());
        }

        return repository.save(apiario);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
