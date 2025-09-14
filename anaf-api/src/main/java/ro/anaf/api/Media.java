package ro.anaf.api;

public interface Media {

    Media with(final String key, final String value);

    Media with(final Media media);

    String value();
}
