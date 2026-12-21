package dev.everton.CadastroDeFuncionarios.Funcionario.Service;

import dev.everton.CadastroDeFuncionarios.Funcionario.DTO.FuncionarioDTO;
import dev.everton.CadastroDeFuncionarios.Funcionario.Mapper.FuncionarioMapper;
import dev.everton.CadastroDeFuncionarios.Funcionario.Model.FuncionarioModel;
import dev.everton.CadastroDeFuncionarios.Funcionario.Repository.FuncionarioRepository;
import org.springframework.stereotype.Service;
import tools.jackson.core.TokenStreamFactory;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service

public class FuncionarioService {
    private final TokenStreamFactory tokenStreamFactory;
    private FuncionarioRepository funcionarioRepository;


    private FuncionarioMapper funcionarioMapper;

    public FuncionarioService(FuncionarioRepository funcionarioRepository, FuncionarioMapper funcionarioMapper, TokenStreamFactory tokenStreamFactory) {
        this.funcionarioRepository = funcionarioRepository;
        this.funcionarioMapper = funcionarioMapper;
        this.tokenStreamFactory = tokenStreamFactory;
    }

    public List<FuncionarioDTO> getFuncionarios() {

        List<FuncionarioModel> funcionarios = funcionarioRepository.findAll();

        return funcionarios.stream()
                .map(funcionarioMapper::map)
                .collect(Collectors.toList());
    }

    public FuncionarioDTO findFuncionariosById(Long id) {
        Optional<FuncionarioModel> funcionario = funcionarioRepository.findById(id);
        return funcionario.map(funcionarioMapper::map).orElse(null);
        
    }

    public FuncionarioDTO createFuncionario(FuncionarioDTO funcionarioDTO) {
        FuncionarioModel funcionario = funcionarioMapper.map(funcionarioDTO);
        funcionario = funcionarioRepository.save(funcionario);
        return funcionarioMapper.map(funcionario);

    }

    public void deleteFuncionario(Long id) {
        funcionarioRepository.deleteById(id);
    }

    public FuncionarioDTO updateFuncionario(Long id, FuncionarioDTO funcionarioDTO) {
       
       Optional<FuncionarioModel> funcionario = funcionarioRepository.findById(id);
       
       if (funcionario.isPresent()) {
           FuncionarioModel funcionarioAtualizado = funcionarioMapper.map(funcionarioDTO);
           funcionarioAtualizado.setId(id);
           FuncionarioModel funcionarioSalvo = funcionarioRepository.save(funcionarioAtualizado);
           
           return funcionarioMapper.map(funcionarioSalvo);
       }
       
        return null;
    }
}
