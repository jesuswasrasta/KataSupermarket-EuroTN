import java.util.List;

public class OffertaMultipla {
    private final List<ArticoloQuantita> articoliInOfferta;

    public OffertaMultipla(List<ArticoloQuantita> articoliInOfferta, long prezzoOfferta) {
        this.articoliInOfferta = articoliInOfferta;
    }

    public Boolean applies(List<Articolo> articoliInCassa) {
        long mele = articoliInCassa.stream().filter(c -> c.getClass().equals(Mela.class)).count();
        long pere = articoliInCassa.stream().filter(c -> c.getClass().equals(Pera.class)).count();
        long banane = articoliInCassa.stream().filter(c -> c.getClass().equals(Banana.class)).count();
        long ananas = articoliInCassa.stream().filter(c -> c.getClass().equals(Ananas.class)).count();

        for (ArticoloQuantita articoloInOfferta : articoliInOfferta) {
            if (articoloInOfferta.getArticolo())
        }
    }
}
