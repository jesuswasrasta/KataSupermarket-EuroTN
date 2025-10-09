import java.util.ArrayList;
import java.util.List;

public class Cassa {
    private final ArrayList<Articolo> items = new ArrayList<>();

    private final List<Offerta> offerte = new ArrayList<>();
    private final OffertaMultipla offertaMultipla = new OffertaMultipla(List.of(new ArticoloQuantita(Mela.class, 4L),new ArticoloQuantita(Pera.class, 2L),new ArticoloQuantita(Banana.class, 2L),new ArticoloQuantita(Ananas.class, 1L)),500L);
    private CustomerDisplay customerDisplay = null;

    public Cassa() {
    }

    public Cassa(CustomerDisplay customerDisplay) {
        this.customerDisplay = customerDisplay;
    }

    {
        offerte.add(new Offerta(3L, 130L, Mela.class));
        offerte.add(new Offerta(2L, 45L, Pera.class));
        offerte.add(new Offerta(3L, 90L, Arancia.class));
    }

    public void scan(final Articolo item) {
        items.add(item);
    }

    public int checkOut() {
        int totaleOfferte = 0;

        // se l'offerta multipla si applica, dobbiamo togliere a mano gli articoli da items
        while (offertaMultipla.applies(items)){
            totaleOfferte += (int) offertaMultipla.getPrezzoOfferta();
            offertaMultipla.getArticoliInOfferta().forEach(aOfferta -> {
                for (int i = 0; i < aOfferta.getQuantita(); i++) {
                    try {
                        items.remove(aOfferta.getArticolo().getDeclaredConstructor().newInstance());
                        System.out.println("Rimosso articolo " + aOfferta.getArticolo().getSimpleName());
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        }

        System.out.println("Totale offerte: " + totaleOfferte);
        System.out.println("Totale items: " + items.size());

        totaleOfferte += offerte.stream()
                                   .map(offerta -> offerta.calcolaTotale(items)
                                                          .intValue())
                                   .reduce(0, Integer::sum);

        final List<Articolo> altro = new ArrayList<>();
        items.forEach(art -> {
            if ((art instanceof Banana) || (art instanceof Ananas)) {
                altro.add(art);
            }
        });

        int totalone = totaleOfferte + altro.stream()
                                    .map(Articolo::prezzo)
                                    .reduce(0, Integer::sum);

        if (customerDisplay != null){
            customerDisplay.display(totalone);
        }

        return totalone;
    }
}
