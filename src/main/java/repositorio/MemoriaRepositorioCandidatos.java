package repositorio;

import java.util.ArrayList;
import java.util.List;
import modelo.Candidato;
import modelo.CandidatoMajoritario;
import modelo.CandidatoProporcional;
import modelo.Cargo;
import modelo.Partido;

/**
 * Candidatos FICTÍCIOS da simulação, guardados na memória.
 * Se quiser trocar nomes ou partidos, edite o método carregar().
 */
public class MemoriaRepositorioCandidatos implements RepositorioCandidatos {

    private final List<Candidato> candidatos = new ArrayList<>();

    public MemoriaRepositorioCandidatos() {
        carregar();
    }

    private void carregar() {
        Partido verde = new Partido(12, "Partido do Verde", "PVE");
        Partido roxo = new Partido(31, "Partido Roxo", "PRO");
        Partido laranja = new Partido(51, "Partido Laranja", "PLA");
        Partido amarelo = new Partido(71, "Partido Amarelo", "PAM");
        Partido azul = new Partido(67, "Partido Azul", "PAZ");

        // Vereadores (proporcional, 5 dígitos)
        candidatos.add(new CandidatoProporcional("Moisés Chagas", "01021", verde, "moises.png"));
        candidatos.add(new CandidatoProporcional("Rafaela Souza", "05103", laranja, "rafaela.png"));
        candidatos.add(new CandidatoProporcional("Carlos Henrique Dias", "07109", amarelo, "carlos.png"));

        // Prefeitos (majoritário, 2 dígitos)
        candidatos.add(new CandidatoMajoritario("Maria Eduarda Macedo", "31", roxo, "mariaeduarda.png"));
        candidatos.add(new CandidatoMajoritario("João Pedro Alves", "67", azul, "joaopedro.png"));
    }

    @Override
    public Candidato buscarPorNumero(String numero, Cargo cargo) {
        for (Candidato c : candidatos) {
            if (c.getCargo() == cargo && c.getNumero().equals(numero)) {
                return c;
            }
        }
        return null;
    }

    @Override
    public List<Candidato> obterTodos(Cargo cargo) {
        List<Candidato> resultado = new ArrayList<>();
        for (Candidato c : candidatos) {
            if (c.getCargo() == cargo) {
                resultado.add(c);
            }
        }
        return resultado;
    }
}
