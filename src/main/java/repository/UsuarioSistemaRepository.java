package repository;

import jakarta.data.repository.Delete;
import jakarta.data.repository.Find;
import jakarta.data.repository.Insert;
import jakarta.data.repository.Repository;
import jakarta.data.repository.Update;
import model.UsuarioSistema;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioSistemaRepository {

    @Insert
    void salvar(UsuarioSistema usuario);

    @Find
    Optional<UsuarioSistema> buscarPorId(Long idUsuario);

    @Find
    Optional<UsuarioSistema> buscarPorEmail(String email);

    @Find
    List<UsuarioSistema> listarTodos();

    @Update
    void atualizar(UsuarioSistema usuario);

    @Delete
    void remover(UsuarioSistema usuario);
}

