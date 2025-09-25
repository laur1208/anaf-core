package ro.anaf.api;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import java.util.stream.Stream;

/**
 * Implementation of contributors details. Contributors acts as a collection of
 * {@link Contributor} instances.
 * 
 * @since 0.0.1
 */
public record StoredContributors(
        Supplier<Stream<Contributor>> beneficiaries
) implements Contributors {

    @Override
    public Iterator<Contributor> iterator() {
        return this.beneficiaries.get().iterator();
    }

    @Override
    public Contributors ofEntity(final String cui) {
        return null;
    }

    @Override
    public Contributor add(Contributor contributor) {
        return null;
    }

    @Override
    public String xml() {
        final AtomicReference<String> xml = new AtomicReference<>("");
        this.beneficiaries.get().forEach(contributor -> xml.set(xml + contributor.printTo(new ToXml("declaratie230"))));
        return xml.get();
    }
}
