package modelo;

import java.time.LocalDateTime;

/**
 * Classe abstrata: todo voto pertence a um cargo e tem data e hora.
 * O voto NÃO guarda nenhuma informação sobre quem votou (sigilo).
 */
public abstract class Voto {

    private final Cargo cargo;
    private final LocalDateTime timestamp;

    protected Voto(Cargo cargo) {
        this.cargo = cargo;
        this.timestamp = LocalDateTime.now();
    }

    public Cargo getCargo() {
        return cargo;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public abstract String getTipo();
}
