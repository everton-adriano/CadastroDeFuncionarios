package dev.everton.CadastroDeFuncionarios.Funcionario.Controller;

import dev.everton.CadastroDeFuncionarios.Funcionario.DTO.FuncionarioDTO;
import dev.everton.CadastroDeFuncionarios.Funcionario.Model.FuncionarioModel;
import dev.everton.CadastroDeFuncionarios.Funcionario.Repository.FuncionarioRepository;
import dev.everton.CadastroDeFuncionarios.Funcionario.Service.FuncionarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.lang.annotation.Repeatable;
import java.util.List;

@RestController
@RequestMapping("funcionarios")
public class FuncionarioController {

    private final FuncionarioService funcionarioService;
    private final FuncionarioRepository funcionarioRepository;

    public FuncionarioController(FuncionarioService funcionarioService, FuncionarioRepository funcionarioRepository) {
        this.funcionarioService = funcionarioService;
        this.funcionarioRepository = funcionarioRepository;
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<String> createFuncionario(@RequestBody FuncionarioDTO funcionario) {
        FuncionarioDTO funcionarioNovo = funcionarioService.createFuncionario(funcionario);
        return ResponseEntity.status(HttpStatus.CREATED).body("Funcionário criado com sucesso" + funcionarioNovo.getNome() + " ID " + funcionarioNovo.getId());
    }

    @GetMapping("/listar")
    public ResponseEntity<List<FuncionarioDTO>> getFuncionarios() {
        List<FuncionarioDTO> funcionariosRetornados = funcionarioService.getFuncionarios();

        return ResponseEntity.ok(funcionariosRetornados);
    }

    @GetMapping("/listar/{id}")
    public ResponseEntity<?> findFuncionarioById(@PathVariable Long id) {

        FuncionarioDTO funcionarioRetornado = funcionarioService.findFuncionariosById(id);

        if (funcionarioRetornado != null) {
            return ResponseEntity.ok(funcionarioRetornado);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Funcionário não encontrado");
        }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<?> updateFuncionario(@PathVariable Long id, @RequestBody FuncionarioDTO funcionario) {
        
        FuncionarioDTO funcionarioAtualizado = funcionarioService.updateFuncionario(id, funcionario);
        
        if (funcionarioAtualizado != null) {
            
            return ResponseEntity.ok(funcionarioAtualizado);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Funcionário inexistente");
        }


    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deleteFuncionario(@PathVariable Long id) {
        if (funcionarioService.findFuncionariosById(id) != null) {
            funcionarioService.deleteFuncionario(id);
            return ResponseEntity.ok("Funcionário deletado com sucesso");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Funcionário não encontrado");
        }

    }


}
