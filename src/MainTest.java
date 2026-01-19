import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class MainTest {

    @Test
    void testCreazioneData() {
        OffsetDateTime data = Main.creaData();
        assertNotNull(data);
    }

    @Test
    void testFormatoFull() {
        OffsetDateTime data = Main.creaData();
        String risultato = Main.formatFull(data);

        assertEquals("venerdì 1 marzo 2002", risultato);
    }

    @Test
    void testFormatoMedium() {
        OffsetDateTime data = Main.creaData();
        String risultato = Main.formatMedium(data);

        assertEquals("1 mar 2002", risultato);
    }

    @Test
    void testFormatoShort() {
        OffsetDateTime data = Main.creaData();
        String risultato = Main.formatShort(data);

        assertEquals("01/03/02", risultato);
    }
}