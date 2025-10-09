import java.util.ArrayList;
import java.util.List;

public class Cassa {
    private final ArrayList<Articolo> items = new ArrayList<>();

    private final List<Offerta> offerte = new ArrayList<>();

    {
        offerte.add(new Offerta(3L, 130L, Mela.class));
        offerte.add(new Offerta(2L, 45L, Pera.class));
        offerte.add(new Offerta(3L, 90L, Arancia.class));

        //* When I check out EXACTLY 4 apples, 2 pears, 2 bananas and 1 pineapple, the system charges 500
        //offerte.add(new OffertaMultipla([4L, Mela.class], [2L, Pera.class], [2L, Banana.class], [1L, Ananas.class], 500L);
    }

    public void scan(final Articolo item) {
        items.add(item);
    }

    public int checkOut() {
        // se l'offerta multipla si applica, dobbiamo togliere a mano gli articoli da items
        //offertaMultipla.applies();
        //items.remove(...);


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
