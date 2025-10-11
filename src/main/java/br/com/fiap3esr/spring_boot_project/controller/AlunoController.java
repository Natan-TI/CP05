package br.com.fiap3esr.spring_boot_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap3esr.spring_boot_project.aluno.Aluno;
import br.com.fiap3esr.spring_boot_project.aluno.AlunoRepository;
import br.com.fiap3esr.spring_boot_project.aluno.DadosCadastroAluno;
import br.com.fiap3esr.spring_boot_project.aluno.DadosListagemAluno;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/alunos")
@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
public class AlunoController {

    @Autowired
    private AlunoRepository repository;

    @PostMapping
    public void cadastrar(@RequestBody @Valid DadosCadastroAluno dados) {
        repository.save(new Aluno(dados));
    }

    @GetMapping
    public Page<DadosListagemAluno> listar(
            @PageableDefault(size = 10, sort = "nome") Pageable pageable) {
        return repository.findAll(pageable).map(DadosListagemAluno::new);
    }
}
