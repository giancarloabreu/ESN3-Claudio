package com.example.universidadeESN3.controller;

import com.example.universidadeESN3.entity.Aluno;
import com.example.universidadeESN3.repository.AlunoRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/alunos")
public class AlunoViewController {

    private final AlunoRepository alunoRepository;

    public AlunoViewController(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    @GetMapping
    public String listar(Model model) {
        var alunosAtivos = alunoRepository.findAll()
                .stream()
                .filter(a -> Boolean.TRUE.equals(a.getActive()))
                .toList();

        model.addAttribute("alunos", alunosAtivos);
        return "alunos/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("aluno", new Aluno());
        return "alunos/form";
    }

    @PostMapping
    public String salvar(@ModelAttribute("aluno") @Valid Aluno aluno,
                         BindingResult result,
                         Model model) {

        // 🔹 Regra de matrícula única
        if (aluno.getMatricula() != null) {
            alunoRepository.findByMatricula(aluno.getMatricula())
                    .ifPresent(existing -> {
                        // se for novo (id null) ou outro aluno com mesma matrícula → erro
                        if (aluno.getId() == null || !existing.getId().equals(aluno.getId())) {
                            result.rejectValue("matricula", "matricula.duplicada",
                                    "Já existe um aluno cadastrado com essa matrícula.");
                        }
                    });
        }

        // Se deu erro de validação, volta pro formulário
        if (result.hasErrors()) {
            return "alunos/form";
        }

        if (aluno.getActive() == null) {
            aluno.setActive(true);
        }

        alunoRepository.save(aluno);
        return "redirect:/alunos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado!"));
        model.addAttribute("aluno", aluno);
        return "alunos/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        alunoRepository.findById(id).ifPresent(a -> {
            a.setActive(false);
            alunoRepository.save(a);
        });
        return "redirect:/alunos";
    }

    @GetMapping("/inativos")
    public String listarInativos(Model model) {
        var inativos = alunoRepository.findAll()
                .stream()
                .filter(a -> Boolean.FALSE.equals(a.getActive()))
                .toList();

        model.addAttribute("alunos", inativos);
        return "alunos/lista-inativos";
    }

    @GetMapping("/reativar/{id}")
    public String reativar(@PathVariable Long id) {
        alunoRepository.findById(id).ifPresent(a -> {
            a.setActive(true);
            alunoRepository.save(a);
        });
        return "redirect:/alunos/inativos";
    }
}
