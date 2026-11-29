package controlador;

import modelo.Candidato;
import modelo.Cargo;
import modelo.VotoBranco;
import modelo.VotoCandidato;
import modelo.VotoNulo;
import repositorio.RepositorioCandidatos;

/** Regras do que acontece quando o eleitor aperta cada tecla. */
public class ControladorVotacao {

    private final Urna urna;
    private final RepositorioCandidatos repositorioCandidatos;
    private String numeroDigitado = "";
    private Candidato candidatoSelecionado = null;
    private boolean brancoSelecionado = false;

    public ControladorVotacao(Urna urna, RepositorioCandidatos repositorioCandidatos) {
        this.urna = urna;
        this.repositorioCandidatos = repositorioCandidatos;
    }

    public void digitarNumero(String digito) {
        if (urna.obterEstado() != EstadoUrna.VOTANDO || brancoSelecionado) {
            return;
        }
        int maximo = urna.obterCargoAtual().getDigitos();
        if (numeroDigitado.length() < maximo) {
            numeroDigitado += digito;
            if (numeroDigitado.length() == maximo) {
                candidatoSelecionado = buscarCandidato();
            }
        }
    }

    public void corrigirNumero() {
        numeroDigitado = "";
        candidatoSelecionado = null;
        brancoSelecionado = false;
    }

    public Candidato buscarCandidato() {
        return repositorioCandidatos.buscarPorNumero(numeroDigitado, urna.obterCargoAtual());
    }

    /** Só vale se nenhum número foi digitado (como na urna real). */
    public void votarEmBranco() {
        if (urna.obterEstado() == EstadoUrna.VOTANDO && numeroDigitado.isEmpty()) {
            brancoSelecionado = true;
        }
    }

    /**
     * Registra o voto atual. Devolve false se ainda não dá para confirmar
     * (número incompleto).
     */
    public boolean confirmarVoto() {
        if (urna.obterEstado() != EstadoUrna.VOTANDO) {
            return false;
        }
        Cargo cargo = urna.obterCargoAtual();
        if (brancoSelecionado) {
            urna.registrarVoto(new VotoBranco(cargo));
        } else if (numeroDigitado.length() == cargo.getDigitos()) {
            if (candidatoSelecionado != null) {
                urna.registrarVoto(new VotoCandidato(cargo, candidatoSelecionado));
            } else {
                urna.registrarVoto(new VotoNulo(cargo));
            }
        } else {
            return false;
        }
        corrigirNumero();
        urna.proximoCargo();
        return true;
    }

    /** Volta ao início para uma nova votação. */
    public void reiniciar() {
        corrigirNumero();
        urna.iniciarSessao();
    }

    public String getNumeroDigitado() {
        return numeroDigitado;
    }

    public Candidato getCandidatoSelecionado() {
        return candidatoSelecionado;
    }

    public boolean isBrancoSelecionado() {
        return brancoSelecionado;
    }

    public Urna getUrna() {
        return urna;
    }
}
