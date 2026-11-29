package modelo;

/** Candidato a cargo majoritário (prefeito): número com 2 dígitos. */
public class CandidatoMajoritario extends Candidato {

    public CandidatoMajoritario(String nome, String numero, Partido partido, String foto) {
        super(nome, numero, partido, foto);
    }

    @Override
    public Cargo getCargo() {
        return Cargo.PREFEITO;
    }

    @Override
    public String getTipo() {
        return "MAJORITARIO";
    }
}
