import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CassaTest {

    @Test
    public void unaMelaCosta50() {
        //ARRANGE: predispongo quanto mi serve per il test
        //ACT: metto in esercizio il SUT (System Under Test)
        //ASSERT: verifico la mia assunzione

        Cassa cassa = new Cassa();
        cassa.scan("mela");
        int result = cassa.checkOut();

        assertEquals(50, result);
    }


    @Test
    public void treMeleCostano150() {
        Cassa cassa = new Cassa();
        cassa.scan("mela");
        cassa.scan("mela");
        cassa.scan("mela");
        int result = cassa.checkOut();

        assertEquals(150, result);
    }

    @Test
    public void unaPeraCosta30() {
        Cassa cassa = new Cassa();
        cassa.scan("pera");
        int result = cassa.checkOut();

        assertEquals(30, result);
    }


    @Test
    public void unAnanasCosta220() {
        Cassa cassa = new Cassa();
        cassa.scan("pineapple");
        int result = cassa.checkOut();

        assertEquals(220, result);
    }


    @Test
    public void unBananaCosta60() {
        Cassa cassa = new Cassa();
        cassa.scan("banana");
        int result = cassa.checkOut();

        assertEquals(60, result);
    }
}

