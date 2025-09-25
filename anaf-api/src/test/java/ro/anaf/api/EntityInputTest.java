package ro.anaf.api;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class EntityInputTest {

    private final EntityInput entity = new EntityInput(
            1,
            "Firma mea",
            "1234",
            "ROBTRL01",
            3.4,
            2
    );

    @Test
    void xml() {
        System.out.println(entity.printTo(new ToXml("bursa_entit")));
        assertEquals("<bursa_entit bifa_entitate=\"1\" den_entitate=\"Firma mea\" cif_entitate=\"1234\" cont_entitate=\"ROBTRL01\" procent=\"3.4\" valabilitate_distribuire=\"2\" acord=\"0\" </bursa_entit>",
                entity.printTo(new ToXml("bursa_entit")));
    }

    @Test
    void check() {
        assertEquals(Optional.of(1).get(), entity.check());
    }

    @Test
    void name() {
        assertEquals("Firma mea", entity.name());
    }

    @Test
    void cui() {
        assertEquals("1234", entity.cui());
    }

    @Test
    void account() {
        assertEquals("ROBTRL01", entity.account());
    }

    @Test
    void percentage() {
        assertEquals(3.4, entity.percentage());
    }

    @Test
    void years() {
        assertEquals(Optional.of(2).get(), entity.years());
    }

    @Test
    void agreement() {
        assertEquals(0, (Object) entity.agreement());
    }
}