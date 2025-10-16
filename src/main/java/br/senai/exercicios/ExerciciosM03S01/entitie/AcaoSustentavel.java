package br.senai.exercicios.ExerciciosM03S01.entitie;

import br.senai.exercicios.ExerciciosM03S01.enums.Categoria;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AcaoSustentavel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Titulo obrigatório")
    @Size(max = 100)
    private String titulo;

    @NotBlank(message = "Descrição obrigatória")
    @Size(max = 500)
    private String descricao;

    @NotBlank(message = "Categoria obrigatória")
    @Enumerated(EnumType.STRING)
    private Categoria categoria;

    @NotBlank
    private LocalDate dataRealizacao;

    @NotBlank
    @Size(max = 100)
    private String responsavel;
}
