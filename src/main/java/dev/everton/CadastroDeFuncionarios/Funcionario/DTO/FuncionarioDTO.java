package dev.everton.CadastroDeFuncionarios.Funcionario.DTO;

import dev.everton.CadastroDeFuncionarios.Profissao.Model.ProfissaoModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class FuncionarioDTO {
    private Long id;
    private String nome;
    private int idade;
    private String email;
    private ProfissaoModel profissoes;
}
