package model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Entity
@NoArgsConstructor
@Getter
@Setter

public class AcessoSistema {
    private int idAcesso;
    private LocalDate datahora;
    private int numeroAcesso;
    private String AcaoRealizada;

}
