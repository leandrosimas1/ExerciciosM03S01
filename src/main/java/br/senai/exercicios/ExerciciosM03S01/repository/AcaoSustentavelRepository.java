package br.senai.exercicios.ExerciciosM03S01.repository;

import br.senai.exercicios.ExerciciosM03S01.entitie.AcaoSustentavel;
import br.senai.exercicios.ExerciciosM03S01.enums.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AcaoSustentavelRepository extends JpaRepository<AcaoSustentavel, Long> {

    List<AcaoSustentavel> findByCategoria(Categoria categoria);

}
