package ro.anaf.api;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class StoredRegisterTest {

    @Test
    void printXml() {
        final Storage storage = mock(Storage.class);

        final Register register = new StoredRegister(
                1,
                LocalDateTime.now(),
                12,
                2024,
                "ASCOR",
                "10208530",
                1,
                storage
        );

        final Entity entity = new EntityInput(
                1,
                "ASCOR",
                "102085300",
                "RONBTRL",
                3.5,
                2,
                0
        );
        final Contributor contributor = new StoredContributor(
                "Rujoiu",
                "Laurentiu-Adrian",
                "V",
                "DINU Lipatti, nr 30",
                "0753465276",
                "rujoiu.laurentiu94@gmail.com",
                "1940812203226",
                1,
                entity
        );
        final Supplier<Stream<Contributor>> contributorsSupplier = () -> Stream.of(contributor);
        final Contributors contributors = new StoredContributors(contributorsSupplier);

        final Contributors all = mock(Contributors.class);
        when(all.ofEntity("102085300")).thenReturn(contributors);
        when(storage.beneficiaries()).thenReturn(all);
        final List<Contributor> contributorList = new ArrayList<>();
        contributorList.add(contributor);
        when(all.iterator()).thenReturn(contributorList.iterator());
        //System.out.println(all.xml());

        System.out.println(
                register.printTo(
                        new ToXml()
                )
        );
    }

}