package repositorio;

import java.util.List;
import modelo.Cargo;
import modelo.Voto;

/** Contrato para guardar votos. Pode ser em memória ou no Firebase. */
public interface RepositorioVotos {

    void salvar(Voto voto);

    List<Voto> obterTodos();

    List<Voto> obterPorCargo(Cargo cargo);

    void limpar();
}
