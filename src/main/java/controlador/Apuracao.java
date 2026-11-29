package controlador;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import modelo.Cargo;
import modelo.Voto;
import modelo.VotoBranco;
import modelo.VotoCandidato;
import modelo.VotoNulo;
import repositorio.RepositorioVotos;

/** Conta os votos guardados no repositório. */
public class Apuracao {

    private final RepositorioVotos repositorioVotos;

    public Apuracao(RepositorioVotos repositorioVotos) {
        this.repositorioVotos = repositorioVotos;
    }

    /** Votos por candidato, do mais votado para o menos votado. */
    public Map<String, Integer> obterContagem(Cargo cargo) {
        Map<String, Integer> contagem = new LinkedHashMap<>();
        for (Voto v : repositorioVotos.obterPorCargo(cargo)) {
            if (v instanceof VotoCandidato) {
                String nome = ((VotoCandidato) v).obterCandidato().getNome()
                        + " (" + ((VotoCandidato) v).obterCandidato().getNumero() + ")";
                contagem.merge(nome, 1, Integer::sum);
            }
        }
        List<Map.Entry<String, Integer>> ordenado = new ArrayList<>(contagem.entrySet());
        ordenado.sort((a, b) -> b.getValue() - a.getValue());
        Map<String, Integer> resultado = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> e : ordenado) {
            resultado.put(e.getKey(), e.getValue());
        }
        return resultado;
    }

    public int obterVotosEmBranco(Cargo cargo) {
        int n = 0;
        for (Voto v : repositorioVotos.obterPorCargo(cargo)) {
            if (v instanceof VotoBranco) n++;
        }
        return n;
    }

    public int obterVotosNulos(Cargo cargo) {
        int n = 0;
        for (Voto v : repositorioVotos.obterPorCargo(cargo)) {
            if (v instanceof VotoNulo) n++;
        }
        return n;
    }

    public ResultadoApuracao obterResultado(Cargo cargo) {
        return new ResultadoApuracao(cargo, obterContagem(cargo),
                obterVotosEmBranco(cargo), obterVotosNulos(cargo),
                repositorioVotos.obterPorCargo(cargo).size());
    }
}
