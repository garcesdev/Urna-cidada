package controlador;

import java.util.List;
import modelo.Cargo;
import modelo.Voto;
import repositorio.RepositorioVotos;

/** A urna: controla o estado da sessão e a ordem dos cargos. */
public class Urna {

    private EstadoUrna estado = EstadoUrna.PARADA;
    private int indiceCargo = 0;
    private final List<Cargo> sequenciaCargos = List.of(Cargo.VEREADOR, Cargo.PREFEITO);
    private final RepositorioVotos repositorioVotos;

    public Urna(RepositorioVotos repositorioVotos) {
        this.repositorioVotos = repositorioVotos;
    }

    public void iniciarSessao() {
        indiceCargo = 0;
        estado = EstadoUrna.VOTANDO;
    }

    public void finalizarSessao() {
        estado = EstadoUrna.FINALIZADA;
    }

    public void registrarVoto(Voto voto) {
        if (estado == EstadoUrna.VOTANDO) {
            repositorioVotos.salvar(voto);
        }
    }

    public Cargo obterCargoAtual() {
        return sequenciaCargos.get(Math.min(indiceCargo, sequenciaCargos.size() - 1));
    }

    /** Passa para o próximo cargo; se era o último, encerra a sessão. */
    public void proximoCargo() {
        indiceCargo++;
        if (indiceCargo >= sequenciaCargos.size()) {
            finalizarSessao();
        }
    }

    public EstadoUrna obterEstado() {
        return estado;
    }
}
