public class Carta {
    private final String simbolo;
    private boolean revealed;
    private boolean matched;

    public Carta(String simbolo) {
        this.simbolo = simbolo;
        this.revealed = false;
        this.matched = false;
    }

    public String getSimbolo() { return simbolo; }
    public boolean isRevealed() { return revealed; }
    public boolean isMatched() { return matched; }

    public void setRevealed(boolean r) { this.revealed = r; }
    public void setMatched(boolean m) { this.matched = m; }

    // Para imprimir en el tablero
    public String render() {
        if (matched) return " " + simbolo + " ";
        if (revealed) return "[" + simbolo + "]";
        return "( )";
    }
}
