package ro.anaf.api;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import java.util.stream.Stream;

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
        AtomicReference<String> xml = new AtomicReference<>("");
        this.beneficiaries.get().forEach(contributor -> xml.set(xml + contributor.xml()));
        return xml.get();
    }
}
