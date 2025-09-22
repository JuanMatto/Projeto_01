package com.example.Spring_boot_aluno_api.service;

import com.example.Spring_boot_aluno_api.model.Aluno;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;


import static org.springframework.http.HttpStatus.NOT_FOUND;


@Service
public class AlunoService {
    private final List<Aluno> alunos = new ArrayList<>();
    private final AtomicLong contadorId = new AtomicLong(0);


    // Lista todos
    public List<Aluno> listarTodos() {
        return new ArrayList<>(alunos);
    }


    // Busca por id
    public Aluno buscarPorId(Long id) {
        return alunos.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Aluno não encontrado"));
    }


    // Adiciona novo (gera id automático)
    public Aluno adicionar(Aluno aluno) {
        Long id = contadorId.incrementAndGet();
        aluno.setId(id);
        alunos.add(aluno);
        return aluno;
    }


    // Atualiza
    public Aluno atualizar(Long id, Aluno alunoAtualizado) {
        Optional<Aluno> existenteOpt = alunos.stream().filter(a -> a.getId().equals(id)).findFirst();
        if (existenteOpt.isEmpty()) {
            throw new ResponseStatusException(NOT_FOUND, "Aluno não encontrado");
        }
        Aluno existente = existenteOpt.get();
        existente.setNome(alunoAtualizado.getNome());
        existente.setCurso(alunoAtualizado.getCurso());
        return existente;
    }

    // Remove
    public void remover(Long id) {
        boolean removed = alunos.removeIf(a -> a.getId().equals(id));
        if (!removed) {
            throw new ResponseStatusException(NOT_FOUND, "Aluno não encontrado");
        }
    }


    // Método utilitário: limpa tudo (útil para testes)
    public void limpar() {
        alunos.clear();
        contadorId.set(0);
    }
}