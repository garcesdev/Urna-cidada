package visao;

import com.google.cloud.firestore.Firestore;
import javax.swing.SwingUtilities;

import controlador.Apuracao;
import controlador.ControladorVotacao;
import controlador.Urna;
import modelo.Cargo;
import repositorio.FirebaseConfig;
import repositorio.FirebaseRepositorio;
import repositorio.FirebaseRepositorioCandidatos;
import repositorio.MemoriaRepositorio;
import repositorio.MemoriaRepositorioCandidatos;
import repositorio.RepositorioCandidatos;
import repositorio.RepositorioVotos;

public class Main {

    public static void main(String[] args) {
        RepositorioVotos repositorioVotos;
        RepositorioCandidatos repositorioCandidatos;

        // Tenta usar o Firebase. Se não der (sem internet ou sem a chave),
        // usa a memória, assim o simulador sempre abre.
        try {
            Firestore db = FirebaseConfig.getFirestore();
            RepositorioCandidatos candidatosFirebase = new FirebaseRepositorioCandidatos(db);
            candidatosFirebase.obterTodos(Cargo.VEREADOR); // teste de conexão
            repositorioCandidatos = candidatosFirebase;
            repositorioVotos = new FirebaseRepositorio(db, candidatosFirebase);
            System.out.println("Conectado ao Firebase.");
        } catch (Exception e) {
            System.out.println("Sem Firebase (" + e.getMessage() + "). Usando memória.");
            repositorioCandidatos = new MemoriaRepositorioCandidatos();
            repositorioVotos = new MemoriaRepositorio();
        }

        final RepositorioVotos votos = repositorioVotos;
        Urna urna = new Urna(votos);
        ControladorVotacao controlador = new ControladorVotacao(urna, repositorioCandidatos);
        Apuracao apuracao = new Apuracao(votos);

        SwingUtilities.invokeLater(() -> {
            TelaUrna tela = new TelaUrna(urna, controlador, apuracao, votos);
            tela.setVisible(true);
        });
    }
}
