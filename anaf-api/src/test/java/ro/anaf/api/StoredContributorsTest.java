package ro.anaf.api;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class StoredContributorsTest {


    @Test
    void printContributors() {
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

        System.out.println(contributors.xml());
    }

    @Test
    void testIterator(){
        final List<Contributor> contributorList = new ArrayList<>();
        contributorList.add(mock(Contributor.class));
        contributorList.add(mock(Contributor.class));
        final Supplier<Stream<Contributor>> contributorsSupplier = contributorList::stream;
        final Contributors contributors = new StoredContributors(contributorsSupplier);
        final Iterator<Contributor> contributorIterator = contributors.iterator();
        int count = 0;
        while (contributorIterator.hasNext()) {
            contributorIterator.next();
            count++;
        }
        assertEquals(2, count);
    }

}