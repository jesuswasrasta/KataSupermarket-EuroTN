import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CassaTest {

    @Test
    public void unaMelaCosta50() {
        //ARRANGE: predispongo quanto mi serve per il test
        Cassa2 cassa = new Cassa2();

        //ACT: metto in esercizio il SUT (System Under Test)
        cassa.scan(new Mela());
        int result = cassa.checkOut();

        //ASSERT: verifico la mia assunzione
        assertEquals(50, result);
    }

    @Test
    public void dueMeleCostano100() {
        Cassa2 cassa = new Cassa2();

        cassa.scan(new Mela());
        cassa.scan(new Mela());

        int result = cassa.checkOut();
        assertEquals(100, result);
    }

    @Test
    public void duePereCostano45() {
        Cassa2 cassa = new Cassa2();

        cassa.scan(new Pera());
        cassa.scan(new Pera());

        int result = cassa.checkOut();

        assertEquals(45, result);
    }

    @Test
    public void dueAnanasCostano440() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Ananas());
        cassa.scan(new Ananas());
        int result = cassa.checkOut();

        assertEquals(440, result);
    }

    @Test
    public void unaAranciaCosta45() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Arancia());
        int result = cassa.checkOut();

        assertEquals(45, result);
    }

    @Test
    public void treAranceCostano90() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        int result = cassa.checkOut();

        assertEquals(90, result);
    }

    @Test
    public void quattroAranceCostano135() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());

        int result = cassa.checkOut();

        assertEquals(135, result);
    }

    @Test
    public void seiAranceCostano180() {
        Cassa2 cassa = new Cassa2();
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
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Arancia());
        cassa.scan(new Arancia());
        cassa.scan(new Mela());
        cassa.scan(new Pera());
        cassa.scan(new Pera());
        int result = cassa.checkOut();

        assertEquals(185, result);
    }

    //@Test
    public void macedonia() {
        Cassa2 cassa = new Cassa2();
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
    public void treMeleCostano130() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        cassa.scan(new Mela());
        int result = cassa.checkOut();

        assertEquals(130, result);
    }

    @Test
    public void unaPeraCosta30() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Pera());
        int result = cassa.checkOut();

        assertEquals(30, result);
    }


    @Test
    public void unAnanasCosta220() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Ananas());
        int result = cassa.checkOut();

        assertEquals(220, result);
    }

    @Test
    public void unBananaCosta60() {
        Cassa2 cassa = new Cassa2();
        cassa.scan(new Banana());
        int result = cassa.checkOut();

        assertEquals(60, result);
    }
}

