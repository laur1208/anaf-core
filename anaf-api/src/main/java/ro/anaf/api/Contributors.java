package ro.anaf.api;

public interface Contributors extends Iterable<Contributor> {

    Contributors ofEntity(final String cui);

    Contributor add(final Contributor contributor);

    String xml();

}
