package dev.everton.CadastroDeFuncionarios.Profissao.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import dev.everton.CadastroDeFuncionarios.Funcionario.Model.FuncionarioModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
@Table(name = "tb_profissoes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class ProfissaoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String nivel;

    @OneToMany(mappedBy = "profissoes")
    @JsonIgnore
    private List<FuncionarioModel> pessoa;
}

