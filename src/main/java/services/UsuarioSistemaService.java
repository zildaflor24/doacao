package services;

import model.UsuarioSistema;
import repository.UsuarioSistemaRepository;

public class UsuarioSistemaService {

    private final UsuarioSistemaRepository repository;

    public UsuarioSistemaService(UsuarioSistemaRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(UsuarioSistema usuario) {

    }
}