package cc.kertaskerja.manrisk.service.risiko;

import cc.kertaskerja.manrisk.exception.RiskException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BentukPengkomunikasianTest {
    @Test
    void normalizesBlankValuesAndChecksLengthAndType() {
        assertNull(BentukPengkomunikasian.normalize(null));
        assertNull(BentukPengkomunikasian.normalize("  \n "));
        assertEquals("x".repeat(1500), BentukPengkomunikasian.normalize("  " + "x".repeat(1500) + "  "));

        for (Object invalid : List.of(42, true, List.of("surat edaran"), "x".repeat(1501))) {
            RiskException error = assertThrows(RiskException.class,
                  () -> BentukPengkomunikasian.normalize(invalid));
            assertEquals(400, error.getStatus());
            assertEquals("RISK_INVALID_INPUT", error.getCode());
        }
    }
}
