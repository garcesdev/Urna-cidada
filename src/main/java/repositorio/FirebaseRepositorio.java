package repositorio;

import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import modelo.Cargo;
import modelo.Voto;
import modelo.VotoBranco;
import modelo.VotoCandidato;
import modelo.VotoNulo;

/**
 * Guarda os votos na coleção "votos" do Cloud Firestore.
 * O documento do voto NÃO tem nenhuma informação do eleitor (sigilo).
 */
public class FirebaseRepositorio implements RepositorioVotos {

    private final Firestore db;
    private final RepositorioCandidatos repositorioCandidatos;

    public FirebaseRepositorio(Firestore db, RepositorioCandidatos repositorioCandidatos) {
        this.db = db;
        this.repositorioCandidatos = repositorioCandidatos;
    }

    @Override
    public void salvar(Voto voto) {
        Map<String, Object> dados = new HashMap<>();
        dados.put("cargo", voto.getCargo().name());
        dados.put("tipo", voto.getTipo());
        dados.put("timestamp", Date.from(
                voto.getTimestamp().atZone(ZoneId.systemDefault()).toInstant()));
        if (voto instanceof VotoCandidato) {
            dados.put("candidatoNumero",
                    ((VotoCandidato) voto).obterCandidato().getNumero());
        }
        FirebaseUtil.aguardar(db.collection("votos").add(dados));
    }

    @Override
    public List<Voto> obterTodos() {
        List<Voto> votos = new ArrayList<>();
        for (Cargo c : Cargo.values()) {
            votos.addAll(obterPorCargo(c));
        }
        return votos;
    }

    @Override
    public List<Voto> obterPorCargo(Cargo cargo) {
        List<QueryDocumentSnapshot> docs = FirebaseUtil.aguardar(
                db.collection("votos").whereEqualTo("cargo", cargo.name()).get())
                .getDocuments();
        List<Voto> votos = new ArrayList<>();
        for (QueryDocumentSnapshot d : docs) {
            String tipo = d.getString("tipo");
            if ("CANDIDATO".equals(tipo)) {
                String numero = d.getString("candidatoNumero");
                votos.add(new VotoCandidato(cargo,
                        repositorioCandidatos.buscarPorNumero(numero, cargo)));
            } else if ("BRANCO".equals(tipo)) {
                votos.add(new VotoBranco(cargo));
            } else if ("NULO".equals(tipo)) {
                votos.add(new VotoNulo(cargo));
            }
        }
        return votos;
    }

    @Override
    public void limpar() {
        List<QueryDocumentSnapshot> docs = FirebaseUtil.aguardar(
                db.collection("votos").get()).getDocuments();
        for (QueryDocumentSnapshot d : docs) {
            FirebaseUtil.aguardar(d.getReference().delete());
        }
    }
}
