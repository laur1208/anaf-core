package ro.anaf.api;

/**
 * Represents a media type with key-value pairs.
 * 
 * @since 0.0.1
 */
public interface Media {

    /**
     * Adds the body to the media.
     *
     * @param body String body
     * @return the updated Media instance
     */
    Media with(final String body);

    /**
     * Adds a key-value pair to the media type.
     *
     * @param key   the key of the media type
     * @param value the value associated with the key
     * @return the updated Media instance
     */
    Media with(final String key, final String value);

    /**
     * Nest another media to the current one
     *
     * @param head Head of the chile nest
     * @return the updated Media instance
     */
    Media nest(final String head);

    /**
     * Retrieves the key of the media type.
     *
     * @return the key as a String
     */
    String value();
}
