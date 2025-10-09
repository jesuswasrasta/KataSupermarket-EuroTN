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
    public void unaMelaCosta50_2() {
        //ARRANGE: predispongo quanto mi serve per il test
        //ACT: metto in esercizio il SUT (System Under Test)
        //ASSERT: verifico la mia assunzione

        Cassa2 cassa = new Cassa2();
        cassa.scan(new Mela());
        int result = cassa.checkOut();

        assertEquals(50, result);
    }


    @Test
    public void dueMeleCostano100() {
        Cassa cassa = new Cassa();
        cassa.scan("mela");
        cassa.scan("mela");
        int result = cassa.checkOut();

        assertEquals(100, result);
    }

    @Test
    public void duePereCostano45() {
        Cassa cassa = new Cassa();
        cassa.scan("pera");
        cassa.scan("pera");
        int result = cassa.checkOut();

        assertEquals(45, result);
    }

    @Test
    public void duePereCostano45_2() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Pera());
        cassa.scan(new Pera());
        int result = cassa.checkOut();

        assertEquals(45, result);
    }

    @Test
    public void dueAnanasCostano440() {
        Cassa cassa = new Cassa();
        cassa.scan("pineapple");
        cassa.scan("pineapple");
        int result = cassa.checkOut();

        assertEquals(440, result);
    }

    @Test
    public void unaAranciaCosta45() {
        Cassa cassa = new Cassa();
        cassa.scan("arancia");
        int result = cassa.checkOut();

        assertEquals(45, result);
    }

    @Test
    public void unaAranciaCosta45_2() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Arancia());
        int result = cassa.checkOut();

        assertEquals(45, result);
    }

    @Test
    public void treAranceCostano90() {
        Cassa cassa = new Cassa();
        cassa.scan("arancia");
        cassa.scan("arancia");
        cassa.scan("arancia");
        int result = cassa.checkOut();

        assertEquals(90, result);
    }

    @Test
    public void treAranceCostano90_2() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        int result = cassa.checkOut();

        assertEquals(90, result);
    }

    @Test
    public void quattroAranceCostano135() {
        Cassa cassa = new Cassa();
        cassa.scan("arancia");
        cassa.scan("arancia");
        cassa.scan("arancia");
        cassa.scan("arancia");
        int result = cassa.checkOut();

        assertEquals(135, result);
    }

    @Test
    public void seiAranceCostano180() {
        Cassa cassa = new Cassa();
        cassa.scan("arancia");
        cassa.scan("arancia");
        cassa.scan("arancia");
        cassa.scan("arancia");
        cassa.scan("arancia");
        cassa.scan("arancia");
        int result = cassa.checkOut();

        assertEquals(180, result);
    }

    @Test
    public void misto() {
        Cassa cassa = new Cassa();
        cassa.scan("arancia");
        cassa.scan("arancia");
        cassa.scan("mela");
        cassa.scan("pera");
        cassa.scan("pera");
        int result = cassa.checkOut();

        assertEquals(185, result);
    }

    //@Test
    public void macedonia() {
        Cassa cassa = new Cassa();
        cassa.scan("mela");
        cassa.scan("mela");
        cassa.scan("mela");
        cassa.scan("mela");
        cassa.scan("pera");
        cassa.scan("pera");
        cassa.scan("banana");
        cassa.scan("banana");
        cassa.scan("pineapple");
        int result = cassa.checkOut();

        assertEquals(500, result);
    }


    @Test
    public void treMeleCostano130() {
        Cassa cassa = new Cassa();
        cassa.scan("mela");
        cassa.scan("mela");
        cassa.scan("mela");
        int result = cassa.checkOut();

        assertEquals(130, result);
    }

    @Test
    public void treMeleCostano130_2() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        int result = cassa.checkOut();

        assertEquals(130, result);
    }

    @Test
    public void unaPeraCosta30() {
        Cassa cassa = new Cassa();
        cassa.scan("pera");
        int result = cassa.checkOut();

        assertEquals(30, result);
    }

    @Test
    public void unaPeraCosta30_2() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Pera());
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
    public void unAnanasCosta220_2() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Ananas());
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

    @Test
    public void unBananaCosta60_2() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Banana());
        int result = cassa.checkOut();

        assertEquals(60, result);
    }
}

