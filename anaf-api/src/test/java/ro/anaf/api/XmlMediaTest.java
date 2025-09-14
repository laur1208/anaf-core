package ro.anaf.api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class XmlMediaTest {

    @Test
    void testValue() {
        final Media media = new XmlMedia("bursa_entit");
        final String xml = media
                .with("bifa_entitate", "1")
                .with("den_entitate", "ASCOR")
                .with("cif_entitate", "10208530")
                .value();

        assertEquals("<bursa_entit bifa_entitate=\"1\" den_entitate=\"ASCOR\" cif_entitate=\"10208530\" </bursa_entit>", xml);
    }

    @Test
    void testWith() {
        final Media media = new XmlMedia("bursa_entit")
                .with("bifa_entitate", "1");

        assertEquals(XmlMedia.class, media.getClass());
        assertNotNull(media.value());
    }

}