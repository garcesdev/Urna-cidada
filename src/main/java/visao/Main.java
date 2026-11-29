package visao;

import javax.swing.SwingUtilities;

import controlador.Apuracao;
import controlador.ControladorVotacao;
import controlador.Urna;
import repositorio.MemoriaRepositorio;
import repositorio.MemoriaRepositorioCandidatos;
import repositorio.RepositorioCandidatos;
import repositorio.RepositorioVotos;

public class Main {

    public static void main(String[] args) {
        // Por enquanto tudo em memória. Para usar o Firebase, bastará trocar
        // estas duas linhas pelas versões Firebase dos repositórios.
        RepositorioVotos repositorioVotos = new MemoriaRepositorio();
        RepositorioCandidatos repositorioCandidatos = new MemoriaRepositorioCandidatos();

        Urna urna = new Urna(repositorioVotos);
        ControladorVotacao controlador = new ControladorVotacao(urna, repositorioCandidatos);
        Apuracao apuracao = new Apuracao(repositorioVotos);

        SwingUtilities.invokeLater(() -> {
            TelaUrna tela = new TelaUrna(urna, controlador, apuracao, repositorioVotos);
            tela.setVisible(true);
        });
    }
}
