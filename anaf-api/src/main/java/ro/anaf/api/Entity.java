package ro.anaf.api;

/**
 * Entity model.
 * 
 * @since 0.0.1
 */
public interface Entity {

    /**
     * Check entity.
     * 
     * @return Integer check
     */
    Integer check();

    /**
     * Entity name.
     * 
     * @return String name
     */
    String name();

    /**
     * Entity CUI.
     * 
     * @return String CUI
     */
    String cui();

    /**
     * Entity account.
     * 
     * @return String account
     */
    String account();

    /**
     * Percentage of the contribution.
     * 
     * @return double percentage
     */
    double percentage();

    /**
     * Number of years the contribution is made.
     * 
     * @return Integer years
     */
    Integer years();

    /**
     * Agreement flag.
     * 
     * @return Integer agreement
     */
    Integer agreement();

    /**
     * Print the representation of the entity with a specific media type.
     *
     * @param media Media media
     * @return String
     */
    String printTo(final Media media);

}
