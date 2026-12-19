package dev.everton.CadastroDeFuncionarios.Funcionario.Controller;

import dev.everton.CadastroDeFuncionarios.Funcionario.DTO.FuncionarioDTO;
import dev.everton.CadastroDeFuncionarios.Funcionario.Model.FuncionarioModel;
import dev.everton.CadastroDeFuncionarios.Funcionario.Repository.FuncionarioRepository;
import dev.everton.CadastroDeFuncionarios.Funcionario.Service.FuncionarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("funcionarios")
public class FuncionarioController {

    final private FuncionarioService funcionarioService;
    private final FuncionarioRepository funcionarioRepository;

    public FuncionarioController(FuncionarioService funcionarioService, FuncionarioRepository funcionarioRepository) {
        this.funcionarioService = funcionarioService;
        this.funcionarioRepository = funcionarioRepository;
    }

    @PostMapping("/cadastrar")
    public FuncionarioDTO createFuncionario(@RequestBody FuncionarioDTO funcionario) {
        return funcionarioService.createFuncionario(funcionario);
    }

    @GetMapping("/listar")
    public List<FuncionarioModel> getFuncionarios() {
        return funcionarioService.getFuncionarios();
    }

    @GetMapping("/listar/{id}")
    public FuncionarioModel findFuncionarioById(@PathVariable Long id) {
        return funcionarioService.findFuncionariosById(id);
    }

    @PutMapping("/atualizar/{id}")
    public FuncionarioModel updateFuncionario(@PathVariable Long id, @RequestBody FuncionarioModel funcionario) {
        return funcionarioService.updateFuncionario(id, funcionario);
    }

    @DeleteMapping("/deletar/{id}")
    public void deleteFuncionario(@PathVariable Long id) {
        funcionarioService.deleteFuncionario(id);
    }


}
