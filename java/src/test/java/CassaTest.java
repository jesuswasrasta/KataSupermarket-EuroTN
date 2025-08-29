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
        cassa.scan("pera");
        cassa.scan("ciabatta");
        int result = cassa.checkOut();

        assertEquals(150, result);
    }
}
