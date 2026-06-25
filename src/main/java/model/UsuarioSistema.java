package model;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class UsuarioSistema {

    @Entity
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter

public class Usuariosistema{

        private int idUsuario;
        private String nomeCompleto;
        private String email;
        private String senha;
        private String status;
        private String perfil;



    }

}
