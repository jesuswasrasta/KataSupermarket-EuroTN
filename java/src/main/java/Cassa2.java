import java.util.ArrayList;
import java.util.List;

public class Cassa2 {
    private final ArrayList<Articolo> items = new ArrayList<>();

    private final List<Offerta> offerte = new ArrayList<>();

    {
        offerte.add(new Offerta(3L, 130L, Mela.class));
        offerte.add(new Offerta(2L, 45L, Pera.class));
        offerte.add(new Offerta(3L, 90L, Arancia.class));
    }

    public void scan(final Articolo item) {
        items.add(item);
    }

    public int checkOut() {

        int totaleOfferte = offerte.stream()
                                   .map(offerta -> offerta.calcolaTotale(items)
                                                          .intValue())
                                   .reduce(0, Integer::sum);

        final List<Articolo> altro = new ArrayList<>();
        items.forEach(art -> {
            if ((art instanceof Banana) || (art instanceof Ananas)) {
                altro.add(art);
            }
        });

        return totaleOfferte + altro.stream()
                                    .map(Articolo::prezzo)
                                    .reduce(0, Integer::sum);
    }
}
