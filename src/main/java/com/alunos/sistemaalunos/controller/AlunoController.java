package com.alunos.sistemaalunos.controller;

import com.alunos.sistemaalunos.model.Aluno;
import com.alunos.sistemaalunos.service.AlunoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("alunos", service.listarTodos());
        return "lista";
    }

    @GetMapping("/novo")
    public String novoAluno(Model model){
        model.addAttribute("aluno", new Aluno());
        return "form";
    }

    @PostMapping("/salvar")
    public String salvar(Aluno aluno){
        service.salvar(aluno);
        return "redirect:/alunos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){
        model.addAttribute("aluno", service.buscarPorId(id));
        return "form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id){
        service.excluir(id);
        return "redirect:/alunos";
    }
}