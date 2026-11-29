package repositorio;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import modelo.Candidato;
import modelo.CandidatoMajoritario;
import modelo.CandidatoProporcional;
import modelo.Cargo;
import modelo.Partido;

/**
 * Lê os candidatos da coleção "candidatos" do Cloud Firestore.
 * Tolera pequenos erros de cadastro (espaços no final, campo faltando).
 */
public class FirebaseRepositorioCandidatos implements RepositorioCandidatos {

    private final Firestore db;

    public FirebaseRepositorioCandidatos(Firestore db) {
        this.db = db;
    }

    @Override
    public Candidato buscarPorNumero(String numero, Cargo cargo) {
        // 1) Caminho rápido: o ID do documento é CARGO_numero (ex.: PREFEITO_31)
        String id = cargo.name() + "_" + numero;
        DocumentSnapshot doc = FirebaseUtil.aguardar(
                db.collection("candidatos").document(id).get());
        if (doc.exists()) {
            return converter(doc);
        }

        // 2) Plano B: varre a coleção e compara cargo e número com tolerância
        List<QueryDocumentSnapshot> docs = lerTodos();
        for (QueryDocumentSnapshot d : docs) {
            if (cargoDoDocumento(d) == cargo && numerosDoDocumento(d).contains(numero)) {
                return converter(d);
            }
        }

        // Não achou: mostra no Terminal o que existe, para facilitar o conserto
        StringBuilder sb = new StringBuilder();
        for (QueryDocumentSnapshot d : docs) {
            sb.append("[id=\"").append(d.getId()).append("\" cargo=")
                    .append(cargoDoDocumento(d)).append(" numeros=")
                    .append(numerosDoDocumento(d)).append("] ");
        }
        System.out.println("Candidato " + cargo + " " + numero
                + " nao encontrado. Documentos lidos: " + sb);
        return null;
    }

    @Override
    public List<Candidato> obterTodos(Cargo cargo) {
        List<Candidato> resultado = new ArrayList<>();
        for (QueryDocumentSnapshot d : lerTodos()) {
            if (cargoDoDocumento(d) == cargo) {
                resultado.add(converter(d));
            }
        }
        return resultado;
    }

    private List<QueryDocumentSnapshot> lerTodos() {
        return FirebaseUtil.aguardar(db.collection("candidatos").get()).getDocuments();
    }

    /** Procura o campo ignorando espaços e maiúsculas no nome (ex.: "partido "). */
    private static Object buscar(Map<String, ?> mapa, String campo) {
        if (mapa == null) {
            return null;
        }
        if (mapa.containsKey(campo)) {
            return mapa.get(campo);
        }
        for (Map.Entry<String, ?> e : mapa.entrySet()) {
            if (e.getKey().trim().equalsIgnoreCase(campo)) {
                return e.getValue();
            }
        }
        return null;
    }

    private static Object valor(DocumentSnapshot doc, String campo) {
        return buscar(doc.getData(), campo);
    }

    /** Lê um campo de texto; devolve null se não existir ou estiver vazio. */
    private static String texto(DocumentSnapshot doc, String campo) {
        Object v = valor(doc, campo);
        if (!(v instanceof String) || ((String) v).trim().isEmpty()) {
            return null;
        }
        return ((String) v).trim();
    }

    private static String sufixoDoId(String id) {
        int sep = id.indexOf('_');
        return (sep >= 0 ? id.substring(sep + 1) : id).trim();
    }

    private static String prefixoDoId(String id) {
        int sep = id.indexOf('_');
        return sep > 0 ? id.substring(0, sep).trim() : null;
    }

    /** Descobre o cargo pelo campo "cargo", ou pelo ID, ou pelo "tipo". */
    private static Cargo cargoDoDocumento(DocumentSnapshot doc) {
        String[] fontes = {texto(doc, "cargo"), prefixoDoId(doc.getId())};
        for (String f : fontes) {
            if (f != null) {
                try {
                    return Cargo.valueOf(f.toUpperCase());
                } catch (IllegalArgumentException e) {
                    // tenta a próxima fonte
                }
            }
        }
        String tipo = texto(doc, "tipo");
        if (tipo != null && tipo.toUpperCase().startsWith("MAJOR")) {
            return Cargo.PREFEITO;
        }
        return Cargo.VEREADOR;
    }

    /** Números possíveis do documento: o campo "numero" e o final do ID. */
    private static List<String> numerosDoDocumento(DocumentSnapshot doc) {
        List<String> numeros = new ArrayList<>();
        String campo = texto(doc, "numero");
        if (campo != null) {
            numeros.add(campo);
        }
        numeros.add(sufixoDoId(doc.getId()));
        return numeros;
    }

    @SuppressWarnings("unchecked")
    private Candidato converter(DocumentSnapshot doc) {
        String id = doc.getId();
        String nome = texto(doc, "nome");
        if (nome == null) {
            throw new IllegalStateException(
                    "Documento \"" + id + "\" sem o campo 'nome' no Firestore");
        }
        String numero = texto(doc, "numero");
        if (numero == null) {
            numero = sufixoDoId(id);
        }
        String foto = texto(doc, "foto");
        Cargo cargo = cargoDoDocumento(doc);

        Partido partido = new Partido(0, "Sem partido", "---");
        Object bruto = valor(doc, "partido");
        if (bruto instanceof Map) {
            Map<String, Object> p = (Map<String, Object>) bruto;
            Object num = buscar(p, "numero");
            Object nomePartido = buscar(p, "nome");
            Object sigla = buscar(p, "sigla");
            partido = new Partido(
                    num instanceof Number ? ((Number) num).intValue() : 0,
                    nomePartido == null ? "Sem partido" : String.valueOf(nomePartido).trim(),
                    sigla == null ? "---" : String.valueOf(sigla).trim());
        } else if (bruto instanceof String && !((String) bruto).trim().isEmpty()) {
            // partido gravado só como texto
            partido = new Partido(0, ((String) bruto).trim(), "---");
        } else {
            System.out.println("Documento \"" + id + "\": campo 'partido' nao e um mapa. "
                    + "Campos encontrados: " + doc.getData());
        }

        if (cargo == Cargo.PREFEITO) {
            return new CandidatoMajoritario(nome, numero, partido, foto);
        }
        return new CandidatoProporcional(nome, numero, partido, foto);
    }
}
