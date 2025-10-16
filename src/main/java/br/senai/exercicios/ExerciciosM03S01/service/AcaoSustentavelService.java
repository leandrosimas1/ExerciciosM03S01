package br.senai.exercicios.ExerciciosM03S01.service;

import br.senai.exercicios.ExerciciosM03S01.dtos.AcaoSustentavelRequest;
import br.senai.exercicios.ExerciciosM03S01.dtos.AcaoSustentavelResponse;
import br.senai.exercicios.ExerciciosM03S01.entitie.AcaoSustentavel;
import br.senai.exercicios.ExerciciosM03S01.enums.Categoria;
import br.senai.exercicios.ExerciciosM03S01.repository.AcaoSustentavelRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AcaoSustentavelService {

    private final AcaoSustentavelRepository repository;
    private List<AcaoSustentavel> acoes;

    public AcaoSustentavelService(AcaoSustentavelRepository repository) {
        this.repository = repository;
    }
    private AcaoSustentavelResponse toResponse(AcaoSustentavel acao) {
        return new AcaoSustentavelResponse(
                acao.getId(),
                acao.getTitulo(),
                acao.getDescricao(),
                acao.getCategoria(),
                acao.getDataRealizacao(),
                acao.getResponsavel()
        );
    }

    private void updateEntityFromRequest(AcaoSustentavel entity, AcaoSustentavelRequest req) {
        entity.setTitulo(req.getTitulo());
        entity.setDescricao(req.getDescricao());
        entity.setCategoria(req.getCategoria());
        entity.setDataRealizacao(req.getDataRealizacao());
        entity.setResponsavel(req.getResponsavel());
    }

    public List<AcaoSustentavelResponse> listarTodas(Categoria categoriaFilter) {
        List<AcaoSustentavel> lista;
        if (categoriaFilter != null) {
            lista = repository.findByCategoria(categoriaFilter);
        } else {
            lista = repository.findAll();
        }
        return lista.stream().map(this::toResponse).collect(Collectors.toList());
    }

    public AcaoSustentavelResponse buscarPorId(Long id) {
        AcaoSustentavel acao = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ação com id " + id + " não encontrada"));
        return toResponse(acao);
    }

    public AcaoSustentavelResponse criar(AcaoSustentavelRequest req) {
        AcaoSustentavel nova = new AcaoSustentavel();
        updateEntityFromRequest(nova, req);
        AcaoSustentavel salva = repository.save(nova);
        return toResponse(salva);
    }

    public AcaoSustentavelResponse atualizar(Long id, AcaoSustentavelRequest req) {
        AcaoSustentavel existente = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ação com id " + id + " não encontrada"));
        updateEntityFromRequest(existente, req);
        AcaoSustentavel salva = repository.save(existente);
        return toResponse(salva);
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Ação com id " + id + " não encontrada");
        }
        repository.deleteById(id);
    }
}
