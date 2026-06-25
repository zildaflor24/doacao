package repository;

import model.AcessoSistema;
import jakarta.data.repository.*;
import java.util.List;
import java.util.Optional;

@Repository
public interface AcessoSistemaRepository {

    @Insert
    void salvar(AcessoSistema acesso);

    @Find
    AcessoSistema buscarPorId(Long id);

    @Find
    List<AcessoSistema> listarTodos();

    @Find
    Optional<AcessoSistema> buscarPorUsuario(String usuario);

    @Update
    void atualizar(AcessoSistema acesso);

    @Delete
    void remover(AcessoSistema acesso);
}