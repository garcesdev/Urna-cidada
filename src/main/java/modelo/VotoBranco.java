package modelo;

public class VotoBranco extends Voto {

    public VotoBranco(Cargo cargo) {
        super(cargo);
    }

    @Override
    public String getTipo() {
        return "BRANCO";
    }
}
