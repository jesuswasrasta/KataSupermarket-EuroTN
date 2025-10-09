import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OffertaMultiplaTest {

    @Test
    public void test() {

        //* When I check out EXACTLY 4 apples, 2 pears, 2 bananas and 1 pineapple, the system charges 500
//        offerte.add(new OffertaMultipla([4L, Mela.class], [2L, Pera.class], [2L, Banana.class], [1L, Ananas.class], 500L);


        List<Articolo> listaArticoliInCassa = new ArrayList<>();
        listaArticoliInCassa.add(new Mela());
        listaArticoliInCassa.add(new Mela());
        listaArticoliInCassa.add(new Mela());
        listaArticoliInCassa.add(new Mela());
        listaArticoliInCassa.add(new Pera());
        listaArticoliInCassa.add(new Pera());
        listaArticoliInCassa.add(new Banana());
        listaArticoliInCassa.add(new Banana());
        listaArticoliInCassa.add(new Ananas());


        ArticoloQuantita mele = new ArticoloQuantita(Mela.class, 4L);
        ArticoloQuantita pere = new ArticoloQuantita(Pera.class, 2L);
        ArticoloQuantita banane = new ArticoloQuantita(Banana.class, 2L);
        ArticoloQuantita ananas = new ArticoloQuantita(Ananas.class, 1L);

        List<ArticoloQuantita> articoliInOfferta = new ArrayList<>();
        articoliInOfferta.add(mele);
        articoliInOfferta.add(pere);
        articoliInOfferta.add(banane);
        articoliInOfferta.add(ananas);

        OffertaMultipla offertaMultipla = new OffertaMultipla(articoliInOfferta, 500L);

        Boolean applies = offertaMultipla.applies(listaArticoliInCassa);

        assertTrue(applies);
    }
}

