package br.senai.exercicios.ExerciciosM03S01.dtos;

import br.senai.exercicios.ExerciciosM03S01.enums.Categoria;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@Data
public class AcaoSustentavelResponse {

    private Long id;
    private String titulo;
    private String descricao;
    private Categoria categoria;
    private LocalDate dataRealizacao;
    private String responsavel;

    public AcaoSustentavelResponse() {
    }

    public AcaoSustentavelResponse(Long id, String titulo, String descricao, Categoria categoria, LocalDate dataRealizacao, String responsavel) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.categoria = categoria;
        this.dataRealizacao = dataRealizacao;
        this.responsavel = responsavel;
    }
}