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
 * Os mesmos dados cadastrados no Firestore. Para mudar, edite carregar().
 */
public class MemoriaRepositorioCandidatos implements RepositorioCandidatos {

    private final List<Candidato> candidatos = new ArrayList<>();

    public MemoriaRepositorioCandidatos() {
        carregar();
    }

    private void carregar() {
        Partido verde = new Partido(11, "Partido do Verde", "PVE");
        Partido roxo = new Partido(31, "Partido Roxo", "PRO");
        Partido laranja = new Partido(53, "Partido do Laranja", "PLA");
        Partido preto = new Partido(67, "Partido Preto", "PPR");

        // Vereadores (proporcional, 5 dígitos)
        candidatos.add(new CandidatoProporcional("Moises Chagas", "01021", verde, "moises.png"));
        candidatos.add(new CandidatoProporcional("Giovani Macedo", "05103", laranja, "giovani.png"));
        candidatos.add(new CandidatoProporcional("Fabiana Elizia", "03051", roxo, "fabiana.png"));

        // Prefeitos (majoritário, 2 dígitos)
        candidatos.add(new CandidatoMajoritario("Maria Eduarda Macedo", "31", roxo, "mariaeduarda.png"));
        candidatos.add(new CandidatoMajoritario("Vinicius Matos", "67", preto, "vinicius.png"));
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
