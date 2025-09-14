package ro.anaf.api;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class StoredContributorTest {

    @InjectMocks
    private final Entity entity = mock(Entity.class);

    private final StoredContributor contributor = new StoredContributor(
            "Ion",
            "Popescu",
            "V",
            "Plantelor",
            "0754367462",
            "ion.pop@gmail.com",
            "198237",
            2,
            entity
    );

    @Test
    void xml() {
        assertEquals("<declaratie230 nume_c=\"Ion\" initiala_c=\"V\" prenume_c=\"Ion\" adresa_c=\"Plantelor\" telefon_c=\"0754367462\" email_c=\"ion.pop@gmail.com\" cif_c=\"198237\" nr_poz=\"2\" </declaratie230>",  contributor.xml());
    }

    @Test
    void lastName() {
        assertEquals("Ion", contributor.lastName());
    }

    @Test
    void firstName() {
        assertEquals("Popescu", contributor.firstName());
    }

    @Test
    void fatherInitial() {
        assertEquals("V", contributor.fatherInitial());
    }

    @Test
    void address() {
        assertEquals("Plantelor", contributor.address());
    }

    @Test
    void phone() {
        assertEquals("0754367462", contributor.phone());
    }

    @Test
    void email() {
        assertEquals("ion.pop@gmail.com", contributor.email());
    }

    @Test
    void cnp() {
        assertEquals("198237", contributor.cnp());
    }

    @Test
    void position() {
        assertEquals(Optional.of(2).get(), contributor.position());
    }

    @Test
    void entity() {
        assertEquals(entity, contributor.entity());
    }
}