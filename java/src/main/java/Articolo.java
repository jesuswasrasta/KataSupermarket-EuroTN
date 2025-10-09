import java.util.Objects;

public abstract class Articolo {

    abstract String nome();

    abstract int prezzo();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Articolo that = (Articolo) o;
        return nome().equals(that.nome());
    }
}
