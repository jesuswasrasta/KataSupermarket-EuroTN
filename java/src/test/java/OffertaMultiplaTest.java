import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OffertaMultiplaTest {

    @Test()
    @DisplayName( "Una offerta multipla si applica se la quantità di oggetti in cassa è maggiore o uguale alla quantità indicata nell'offerta")
    public void UnaOffertaMultiplaSiApplicaSeNumeroArticoliInCassaMaggioreOUgualeArticoliInOfferta() {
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

    @Test()
    @DisplayName( "Una offerta multipla NON si applica se la quantità di oggetti in cassa è maggiore o uguale alla quantità indicata nell'offerta")
    public void OffertaMultiplaNONSiApplica() {
        List<Articolo> listaArticoliInCassa = new ArrayList<>();
        //manca una mela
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

        assertFalse(applies);
    }
}

