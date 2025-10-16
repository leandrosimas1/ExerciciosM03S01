package br.senai.exercicios.ExerciciosM03S01.controller;

import br.senai.exercicios.ExerciciosM03S01.dtos.AcaoSustentavelRequest;
import br.senai.exercicios.ExerciciosM03S01.dtos.AcaoSustentavelResponse;
import br.senai.exercicios.ExerciciosM03S01.enums.Categoria;
import br.senai.exercicios.ExerciciosM03S01.service.AcaoSustentavelService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/acao")
public class AcaoSustentavelControler {

    private final AcaoSustentavelService service;

    public AcaoSustentavelControler(AcaoSustentavelService service) {
        this.service = service;
    }
    public ResponseEntity<List<AcaoSustentavelResponse>> listarTodas(
            @RequestParam(name = "categoria", required = false) Categoria categoria
    ) {
        List<AcaoSustentavelResponse> lista = service.listarTodas(categoria);
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AcaoSustentavelResponse> buscarPorId(@PathVariable Long id) {
        AcaoSustentavelResponse resp = service.buscarPorId(id);
        return ResponseEntity.ok(resp);
    }

    @PostMapping
    public ResponseEntity<AcaoSustentavelResponse> criar(
            @Valid @RequestBody AcaoSustentavelRequest request,
            UriComponentsBuilder uriBuilder
    ) {
        AcaoSustentavelResponse criado = service.criar(request);
        URI uri = uriBuilder.path("/acoes/{id}").buildAndExpand(criado.getId()).toUri();
        return ResponseEntity.created(uri).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AcaoSustentavelResponse> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody AcaoSustentavelRequest request
    ) {
        AcaoSustentavelResponse atualizado = service.atualizar(id, request);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
