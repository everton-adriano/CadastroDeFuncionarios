package dev.everton.CadastroDeFuncionarios.Funcionario.Mapper;

import dev.everton.CadastroDeFuncionarios.Funcionario.DTO.FuncionarioDTO;
import dev.everton.CadastroDeFuncionarios.Funcionario.Model.FuncionarioModel;
import org.springframework.stereotype.Component;

@Component
public class FuncionarioMapper {
    public FuncionarioModel map(FuncionarioDTO funcionarioDTO){
        FuncionarioModel funcionarioModel = new FuncionarioModel();
        
        funcionarioModel.setId(funcionarioDTO.getId());
        funcionarioModel.setEmail(funcionarioDTO.getEmail());
        funcionarioModel.setIdade(funcionarioDTO.getIdade());
        funcionarioModel.setNome(funcionarioDTO.getNome());
        funcionarioModel.setProfissoes(funcionarioDTO.getProfissoes());
        
        return funcionarioModel;
    }
    
    public FuncionarioDTO map(FuncionarioModel funcionarioModel){
        
        FuncionarioDTO funcionarioDTO = new FuncionarioDTO();
        
        funcionarioDTO.setId(funcionarioModel.getId());
        funcionarioDTO.setEmail(funcionarioModel.getEmail());
        funcionarioDTO.setIdade(funcionarioModel.getIdade());
        funcionarioDTO.setNome(funcionarioModel.getNome());
        funcionarioDTO.setProfissoes(funcionarioModel.getProfissoes());
        
        return funcionarioDTO;
    }
}
