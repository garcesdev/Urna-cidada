package controlador;

import java.util.Map;
import modelo.Cargo;

public class ResultadoApuracao {

    private final Cargo cargo;
    private final Map<String, Integer> votos;
    private final int votosEmBranco;
    private final int votosNulos;
    private final int totalVotos;

    public ResultadoApuracao(Cargo cargo, Map<String, Integer> votos,
                             int votosEmBranco, int votosNulos, int totalVotos) {
        this.cargo = cargo;
        this.votos = votos;
        this.votosEmBranco = votosEmBranco;
        this.votosNulos = votosNulos;
        this.totalVotos = totalVotos;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public Map<String, Integer> getVotos() {
        return votos;
    }

    public int getVotosEmBranco() {
        return votosEmBranco;
    }

    public int getVotosNulos() {
        return votosNulos;
    }

    public int getTotalVotos() {
        return totalVotos;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(cargo.getDescricao().toUpperCase()).append(" (").append(totalVotos).append(" votos)\n");
        if (votos.isEmpty()) {
            sb.append("  Nenhum voto em candidato\n");
        }
        for (Map.Entry<String, Integer> e : votos.entrySet()) {
            sb.append("  ").append(e.getKey()).append(": ").append(e.getValue()).append("\n");
        }
        sb.append("  Brancos: ").append(votosEmBranco).append("\n");
        sb.append("  Nulos: ").append(votosNulos).append("\n");
        return sb.toString();
    }
}
