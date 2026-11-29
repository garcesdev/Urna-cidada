package repositorio;

import java.util.List;
import modelo.Candidato;
import modelo.Cargo;

/** Contrato para buscar candidatos. Pode ser em memória ou no Firebase. */
public interface RepositorioCandidatos {

    Candidato buscarPorNumero(String numero, Cargo cargo);

    List<Candidato> obterTodos(Cargo cargo);
}
