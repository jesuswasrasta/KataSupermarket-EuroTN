import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CassaTest {

    @Test
    public void unaMelaCosta50() {
        //ARRANGE: predispongo quanto mi serve per il test
        Cassa cassa = new Cassa();

        //ACT: metto in esercizio il SUT (System Under Test)
        cassa.scan(new Mela());
        int result = cassa.checkOut();

        //ASSERT: verifico la mia assunzione
        assertEquals(50, result);
    }

    @Test
    @DisplayName("Il customer-display mostra 'Totale: 50' per 1 mela")
    public void unaMelaCosta50SulDisplay() {
        //SPY: un finto customer display che tiene conto di come è chiamato
        CustomerDisplaySpy customerDisplaySpy = new CustomerDisplaySpy();

        Cassa cassa = new Cassa(customerDisplaySpy);

        //ACT: metto in esercizio il SUT (System Under Test)
        cassa.scan(new Mela());
        int result = cassa.checkOut();

        //ASSERT: verifico la mia assunzione
        assertEquals(50, customerDisplaySpy.getTotalone());
    }


    @Test
    public void dueMeleCostano100() {
        Cassa cassa = new Cassa();

        cassa.scan(new Mela());
        cassa.scan(new Mela());

        int result = cassa.checkOut();
        assertEquals(100, result);
    }

    @Test
    public void duePereCostano45() {
        Cassa cassa = new Cassa();

        cassa.scan(new Pera());
        cassa.scan(new Pera());

        int result = cassa.checkOut();

        assertEquals(45, result);
    }

    @Test
    public void dueAnanasCostano440() {
        Cassa cassa = new Cassa();
        cassa.scan(new Ananas());
        cassa.scan(new Ananas());
        int result = cassa.checkOut();

        assertEquals(440, result);
    }

    @Test
    public void unaAranciaCosta45() {
        Cassa cassa = new Cassa();
        cassa.scan(new Arancia());
        int result = cassa.checkOut();

        assertEquals(45, result);
    }

    @Test
    public void treAranceCostano90() {
        Cassa cassa = new Cassa();
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        int result = cassa.checkOut();

        assertEquals(90, result);
    }

    @Test
    public void quattroAranceCostano135() {
        Cassa cassa = new Cassa();
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());

        int result = cassa.checkOut();

        assertEquals(135, result);
    }

    @Test
    public void seiAranceCostano180() {
        Cassa cassa = new Cassa();
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());

        int result = cassa.checkOut();

        assertEquals(180, result);
    }

    @Test
    public void misto() {
        Cassa cassa = new Cassa();
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Mela());
        cassa.scan(new Pera());
        cassa.scan(new Pera());
        int result = cassa.checkOut();

        assertEquals(185, result);
    }

    @Test
    @DisplayName("Fruit Salad: offerta multipla; si applica solo se presenti 4 mele, 2 pere, 2 banane, 1 ananas")
    public void macedonia() {
        Cassa cassa = new Cassa();
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Pera());
        cassa.scan(new Pera());
        cassa.scan(new Banana());
        cassa.scan(new Banana());
        cassa.scan(new Ananas());
        int result = cassa.checkOut();

        assertEquals(500, result);
    }

    @Test
    @DisplayName("Fruit Salad: offerta multipla; vale anche per multipli di prodotto (ad es. 8 mele, 4 pere, 4 banane, 2 ananas")
    public void macedonieMultiple() {
        Cassa cassa = new Cassa();
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Pera());
        cassa.scan(new Pera());
        cassa.scan(new Banana());
        cassa.scan(new Banana());
        cassa.scan(new Ananas());

        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Pera());
        cassa.scan(new Pera());
        cassa.scan(new Banana());
        cassa.scan(new Banana());
        cassa.scan(new Ananas());

        int result = cassa.checkOut();

        assertEquals(1000, result);
    }


    @Test
    @DisplayName("Fruit Salad: offerta multipla; i prodotti rimanenti li paghi col loro prezzo singolo")
    public void macedonieMultiplePiuAltriArticoli() {
        Cassa cassa = new Cassa();
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Pera());
        cassa.scan(new Pera());
        cassa.scan(new Banana());
        cassa.scan(new Banana());
        cassa.scan(new Ananas());

        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Pera());
        cassa.scan(new Pera());
        cassa.scan(new Banana());
        cassa.scan(new Banana());
        cassa.scan(new Ananas());

        cassa.scan(new Mela()); //50
        cassa.scan(new Pera()); //30
        cassa.scan(new Banana()); //60
        cassa.scan(new Ananas()); //220

        int result = cassa.checkOut();

        assertEquals(1360, result);
    }


    @Test
    @DisplayName("Fruit Salad: offerta multipla; per i prodotti rimanenti si applicano le altre offerte o loro prezzo singolo")
    public void macedonieMultiplePiuOffertaMelePiuAltriArticoli() {
        Cassa cassa = new Cassa();
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Pera());
        cassa.scan(new Pera());
        cassa.scan(new Banana());
        cassa.scan(new Banana());
        cassa.scan(new Ananas());

        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Pera());
        cassa.scan(new Pera());
        cassa.scan(new Banana());
        cassa.scan(new Banana());
        cassa.scan(new Ananas());

        cassa.scan(new Mela()); //50
        cassa.scan(new Mela()); //50
        cassa.scan(new Mela()); //50

        cassa.scan(new Mela()); //50
        cassa.scan(new Pera()); //30
        cassa.scan(new Banana()); //60
        cassa.scan(new Ananas()); //220

        int result = cassa.checkOut();

        assertEquals(1000 + 130 + 360, result);
    }


    @Test
    public void treMeleCostano130() {
        Cassa cassa = new Cassa();
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        int result = cassa.checkOut();

        assertEquals(130, result);
    }

    @Test
    public void unaPeraCosta30() {
        Cassa cassa = new Cassa();
        cassa.scan(new Pera());
        int result = cassa.checkOut();

        assertEquals(30, result);
    }


    @Test
    public void unAnanasCosta220() {
        Cassa cassa = new Cassa();
        cassa.scan(new Ananas());
        int result = cassa.checkOut();

        assertEquals(220, result);
    }

    @Test
    public void unBananaCosta60() {
        Cassa cassa = new Cassa();
        cassa.scan(new Banana());
        int result = cassa.checkOut();

        assertEquals(60, result);
    }

    private static class CustomerDisplaySpy implements CustomerDisplay {
        public int getTotalone() {
            return totalone;
        }

        private int totalone = 0;

        @Override
        public void display(int totalone) {
            this.totalone =+ totalone;
        }
    }
}

