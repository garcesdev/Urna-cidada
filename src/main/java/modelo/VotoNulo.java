package modelo;

public class VotoNulo extends Voto {

    public VotoNulo(Cargo cargo) {
        super(cargo);
    }

    @Override
    public String getTipo() {
        return "NULO";
    }
}
