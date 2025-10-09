import java.util.ArrayList;
import java.util.List;

public class Offerta {

    private final Long soglia;
    private final Long valore;
    private final Class<?> tipoArticolo;

    public Offerta(final Long soglia, final Long valore, Class<?> tipoArticolo) {
        this.soglia = soglia;
        this.valore = valore;
        this.tipoArticolo = tipoArticolo;
    }

    public Long calcolaTotale(List<Articolo> articoli) {

        final List<Articolo> artOfferta = new ArrayList<>();
        articoli.forEach(art -> {
            if (art.getClass()
                   .equals(tipoArticolo)) {
                artOfferta.add(art);
            }
        });

        if (artOfferta.isEmpty()) {
            return 0L;
        }

        long pereCount = artOfferta.size();

        return Long.valueOf(pereCount / soglia)
                   .intValue() * valore + pereCount % soglia * artOfferta.getFirst()
                                                                         .prezzo();
    }
}
