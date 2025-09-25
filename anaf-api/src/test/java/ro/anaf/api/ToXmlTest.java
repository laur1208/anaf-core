package ro.anaf.api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ToXmlTest {

    @Test
    void with() {
        final Media xml = new ToXml("declaratie230");
        xml.with("nume_c", "123");

        final Media entitate = new ToXml("bursa_entit").with("den_entitate", "1");

//        xml.with(entitate);

        System.out.println(xml.value());
    }

    @Test
    void value() {
    }
}