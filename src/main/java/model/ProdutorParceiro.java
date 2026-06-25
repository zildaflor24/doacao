package model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
@Table(name = "fornecedores")
public class ProdutorParceiro {
    @Id
    private String cnpj;
    @Column(name = "razao_social")
    private String razaoSocial;
    @Embedded
    private AcessoSistema endereco;


}
