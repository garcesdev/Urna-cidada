package modelo;

public class Partido {

    private final int numero;
    private final String nome;
    private final String sigla;

    public Partido(int numero, String nome, String sigla) {
        this.numero = numero;
        this.nome = nome;
        this.sigla = sigla;
    }

    public int getNumero() {
        return numero;
    }

    public String getNome() {
        return nome;
    }

    public String getSigla() {
        return sigla;
    }

    @Override
    public String toString() {
        return sigla + " - " + nome;
    }
}
