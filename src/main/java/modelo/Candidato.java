package modelo;

/**
 * Classe abstrata: define o que todo candidato tem,
 * mas cada tipo (proporcional ou majoritário) decide
 * como valida o número e a qual cargo concorre.
 */
public abstract class Candidato {

    private final String nome;
    private final String numero;
    private final Partido partido;
    private final String foto;

    protected Candidato(String nome, String numero, Partido partido, String foto) {
        this.nome = nome;
        this.numero = numero;
        this.partido = partido;
        this.foto = foto;
    }

    public String getNome() {
        return nome;
    }

    public String getNumero() {
        return numero;
    }

    public Partido getPartido() {
        return partido;
    }

    public String getFoto() {
        return foto;
    }

    /** Verifica se o número tem o formato correto para o cargo. */
    public boolean validarNumero() {
        return numero != null
                && numero.matches("\\d{" + getCargo().getDigitos() + "}");
    }

    public abstract Cargo getCargo();

    public abstract String getTipo();

    @Override
    public String toString() {
        return nome + " (" + numero + ") - " + partido;
    }
}
