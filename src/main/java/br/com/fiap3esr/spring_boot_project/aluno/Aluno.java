package br.com.fiap3esr.spring_boot_project.aluno;

import br.com.fiap3esr.spring_boot_project.domain.endereco.Endereco;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "alunos")
@Getter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode(of = "id")
public class Aluno {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank private String nome;

    @Email @NotBlank
    private String email;

    @NotBlank private String telefone;

    @NotBlank private String cpf;

    @Embedded
    @NotNull @Valid
    private Endereco endereco;

    public Aluno(DadosCadastroAluno d) {
        this.nome = d.nome();
        this.email = d.email();
        this.telefone = d.telefone();
        this.cpf = d.cpf().replaceAll("\\D", "");
        this.endereco = new Endereco(d.endereco());
    }
}
