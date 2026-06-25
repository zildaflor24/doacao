package model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class ProdutoSustentavel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @ManyToOne
    @JoinColumn (name = "fornecedor")
    private ProdutorParceiro fornecedor;
    @ManyToOne
    @JoinColumn (name = "produtoSustenatvel")
    private ProdutoSustentavel produtoSustentavel;
    private LocalDateTime hora;

}
