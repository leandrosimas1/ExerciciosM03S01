package br.senai.exercicios.ExerciciosM03S01.dtos;

import br.senai.exercicios.ExerciciosM03S01.entitie.AcaoSustentavel;
import br.senai.exercicios.ExerciciosM03S01.enums.Categoria;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AcaoSustentavelRequest {

    @NotBlank(message = "Título é obrigatório")
    @Size(max = 120, message = "Título deve ter no máximo 120 caracteres")
    private String titulo;

    @NotBlank(message = "Descrição é obrigatória")
    @Size(max = 2000, message = "Descrição deve ter no máximo 2000 caracteres")
    private String descricao;

    @NotNull(message = "Categoria é obrigatória")
    private Categoria categoria;

    @NotNull(message = "Data de realização é obrigatória")
    @PastOrPresent(message = "Data de realização deve ser hoje ou no passado")
    private LocalDate dataRealizacao;

    @NotBlank(message = "Responsável é obrigatório")
    @Size(max = 150, message = "Responsável deve ter no máximo 150 caracteres")
    private String responsavel;

}
