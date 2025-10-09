import java.util.List;

public class OffertaMultipla {
    private final List<ArticoloQuantita> articoliInOfferta;
    private final long prezzoOfferta;

    public OffertaMultipla(List<ArticoloQuantita> articoliInOfferta, long prezzoOfferta) {
        this.articoliInOfferta = articoliInOfferta;
        this.prezzoOfferta = prezzoOfferta;
    }

    public Boolean applies(List<Articolo> articoliInCassa) {

        boolean offertaOk = true;
        for (ArticoloQuantita articoloInOfferta : articoliInOfferta) {
            offertaOk = offertaOk
                    && articoliInCassa.stream().filter(
                            c -> c.getClass().equals(articoloInOfferta.getArticolo())).count()
                    >= articoloInOfferta.getQuantita();
        }

        return offertaOk;
    }

    public List<ArticoloQuantita> getArticoliInOfferta() {
        return articoliInOfferta;
    }

    public long getPrezzoOfferta() {
        return prezzoOfferta;
    }
}
