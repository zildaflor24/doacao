package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter

public class BeneficiarioIndividual {

    @Id
    private String Idfamilia;
    private String cpf;
    private String nome;
    private LocalDate dataDeNascimento;
    private String statusEmprego;

    @ManyToOne
    @JoinColumn(name = "id_familia")
    private FamiliaBeneficiaria familia;
}
