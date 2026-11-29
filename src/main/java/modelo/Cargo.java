package modelo;

/**
 * Cargos disputados na simulação.
 * VEREADOR é proporcional (número com 5 dígitos);
 * PREFEITO é majoritário (número com 2 dígitos).
 */
public enum Cargo {
    VEREADOR("Vereador", 5),
    PREFEITO("Prefeito", 2);

    private final String descricao;
    private final int digitos;

    Cargo(String descricao, int digitos) {
        this.descricao = descricao;
        this.digitos = digitos;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getDigitos() {
        return digitos;
    }
}
