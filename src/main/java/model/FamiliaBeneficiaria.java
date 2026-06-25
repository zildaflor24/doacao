package model;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter

public class FamiliaBeneficiaria {
    @Id
    private String familia;
    private String nomeResponsavel;
    private double rendafamiliarinicial;
    @Embedded
    private LocalDate dataCadastro;
    private double rendaFamiliarAtual;
    private String cep;
    private String cidade;
    private String numero;
    private String rua;
    private String bairro;

}
