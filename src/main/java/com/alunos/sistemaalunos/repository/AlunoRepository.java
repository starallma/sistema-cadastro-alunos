package com.alunos.sistemaalunos.repository;

import com.alunos.sistemaalunos.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}