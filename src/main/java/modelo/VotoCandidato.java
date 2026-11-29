package modelo;

public class VotoCandidato extends Voto {

    private final Candidato candidato;

    public VotoCandidato(Cargo cargo, Candidato candidato) {
        super(cargo);
        this.candidato = candidato;
    }

    public Candidato obterCandidato() {
        return candidato;
    }

    @Override
    public String getTipo() {
        return "CANDIDATO";
    }
}
