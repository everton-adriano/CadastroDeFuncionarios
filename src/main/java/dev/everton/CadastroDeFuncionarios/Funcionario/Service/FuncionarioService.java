package dev.everton.CadastroDeFuncionarios.Funcionario.Service;

import dev.everton.CadastroDeFuncionarios.Funcionario.DTO.FuncionarioDTO;
import dev.everton.CadastroDeFuncionarios.Funcionario.Mapper.FuncionarioMapper;
import dev.everton.CadastroDeFuncionarios.Funcionario.Model.FuncionarioModel;
import dev.everton.CadastroDeFuncionarios.Funcionario.Repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class FuncionarioService {
    private FuncionarioRepository funcionarioRepository;

    
    private FuncionarioMapper funcionarioMapper;

    public FuncionarioService(FuncionarioRepository funcionarioRepository, FuncionarioMapper funcionarioMapper) {
        this.funcionarioRepository = funcionarioRepository;
        this.funcionarioMapper = funcionarioMapper;
    }

    public List<FuncionarioModel> getFuncionarios() {
        return funcionarioRepository.findAll();

    }

    public FuncionarioModel findFuncionariosById(Long id) {
        Optional<FuncionarioModel> funcionarioModel = funcionarioRepository.findById(id);
        return funcionarioModel.orElse(null);
    }

    public FuncionarioDTO createFuncionario(FuncionarioDTO funcionarioDTO) {
        FuncionarioModel funcionario = funcionarioMapper.map(funcionarioDTO);
        funcionario = funcionarioRepository.save(funcionario);
        return funcionarioMapper.map(funcionario);

    }

    public void deleteFuncionario(Long id) {
        funcionarioRepository.deleteById(id);
    }

    public FuncionarioModel updateFuncionario(Long id, FuncionarioModel funcionario) {
        if (funcionarioRepository.existsById(id)) {
            funcionario.setId(id);
            return funcionarioRepository.save(funcionario);
        }

        return null;
    }
}
