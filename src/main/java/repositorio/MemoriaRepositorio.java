package repositorio;

import java.util.ArrayList;
import java.util.List;
import modelo.Cargo;
import modelo.Voto;

/** Guarda os votos na memória do programa (somem ao fechar). */
public class MemoriaRepositorio implements RepositorioVotos {

    private final List<Voto> votos = new ArrayList<>();

    @Override
    public void salvar(Voto voto) {
        votos.add(voto);
    }

    @Override
    public List<Voto> obterTodos() {
        return new ArrayList<>(votos);
    }

    @Override
    public List<Voto> obterPorCargo(Cargo cargo) {
        List<Voto> resultado = new ArrayList<>();
        for (Voto v : votos) {
            if (v.getCargo() == cargo) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    @Override
    public void limpar() {
        votos.clear();
    }
}
