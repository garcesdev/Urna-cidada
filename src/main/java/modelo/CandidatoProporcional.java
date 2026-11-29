package modelo;

/** Candidato a cargo proporcional (vereador): número com 5 dígitos. */
public class CandidatoProporcional extends Candidato {

    public CandidatoProporcional(String nome, String numero, Partido partido, String foto) {
        super(nome, numero, partido, foto);
    }

    @Override
    public Cargo getCargo() {
        return Cargo.VEREADOR;
    }

    @Override
    public String getTipo() {
        return "PROPORCIONAL";
    }
}
