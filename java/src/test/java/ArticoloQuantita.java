import java.util.Objects;

public class ArticoloQuantita {
    public Class<? extends Articolo> getArticolo() {
        return articolo;
    }

    public long getQuantita() {
        return quantita;
    }

    private final Class<? extends Articolo> articolo;
    private final long quantita;

    public ArticoloQuantita(Class<? extends Articolo> articolo, long quantita) {
        this.articolo = articolo;
        this.quantita = quantita;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ArticoloQuantita that = (ArticoloQuantita) o;
        return quantita == that.quantita && Objects.equals(articolo, that.articolo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(articolo, quantita);
    }
}
