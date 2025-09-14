package ro.anaf.api;

/**
 * Represents a media type with key-value pairs.
 * 
 * @since 0.0.1
 */
public interface Media {

    /**
     * Adds a key-value pair to the media type.
     *
     * @param key   the key of the media type
     * @param value the value associated with the key
     * @return the updated Media instance
     */
    Media with(final String key, final String value);

    /**
     * Merges another Media instance into this one.
     *
     * @param media the Media instance to merge
     * @return the updated Media instance
     */
    Media with(final Media media);

    /**
     * Retrieves the key of the media type.
     *
     * @return the key as a String
     */
    String value();
}
