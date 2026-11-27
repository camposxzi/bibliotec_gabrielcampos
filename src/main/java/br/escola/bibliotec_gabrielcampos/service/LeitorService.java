package br.escola.bibliotec_gabrielcampos.service;

import br.escola.bibliotec_gabrielcampos.model.Leitor;
import br.escola.bibliotec_gabrielcampos.repository.LeitorRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LeitorService {

    private final LeitorRepository leitorRepository;

    public LeitorService(LeitorRepository leitorRepository) {
        this.leitorRepository = leitorRepository;
    }

    public List<Leitor> listarTodos() {
        return leitorRepository.findAllByOrderByNomeAsc();
    }

    public boolean matriculaJaExiste(Leitor leitor) {

        if (leitor.getMatricula() == null) {
            return false;
        }

        return leitorRepository.findByMatricula(
                leitor.getMatricula().trim()
        ).filter(existente ->
                !existente.getId().equals(leitor.getId())
        ).isPresent();
    }

    public void salvar(Leitor leitor) {

        leitor.setNome(leitor.getNome().trim());

        leitor.setMatricula(
                leitor.getMatricula().trim()
        );

        if (leitor.getEmail() != null) {

            leitor.setEmail(leitor.getEmail().trim());

            if (leitor.getEmail().isEmpty()) {
                leitor.setEmail(null);
            }
        }

        leitorRepository.save(leitor);
    }

    public Optional<Leitor> buscarPorId(Long id) {
        return leitorRepository.findById(id);
    }

    public void excluir(Long id) {
        leitorRepository.deleteById(id);
    }
}
