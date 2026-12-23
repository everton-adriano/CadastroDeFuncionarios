package dev.everton.CadastroDeFuncionarios.Funcionario.Model;

import dev.everton.CadastroDeFuncionarios.Profissao.Model.ProfissaoModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "tb_funcionarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "profissoes")

public class FuncionarioModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private int idade;

    @Column(unique = true)
    private String email;

    @ManyToOne
    @JoinColumn(name = "profissoes_id")
    private ProfissaoModel profissoes;
}
