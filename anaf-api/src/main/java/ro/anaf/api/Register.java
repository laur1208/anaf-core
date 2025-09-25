package ro.anaf.api;

import java.time.LocalDateTime;

/**
 * Register model.
 *
 * @since 0.0.1
 */
public interface Register {

    /**
     * Number of the register.
     *
     * @return Integer number
     */
    Integer number();

    /**
     * Date when the register was completed.
     *
     * @return LocalDateTime date
     */
    LocalDateTime date();

    /**
     * Month when the register was completed.
     *
     * @return Integer month
     */
    Integer month();

    /**
     * Year of the contribution.
     *
     * @return Integer year
     */
    Integer year();

    /**
     * Name of the legal entity which is the beneficiary of the contribution.
     *
     * @return String entity
     */
    String entityName();

    /**
     * Number of contributors in the register.
     *
     * @return Integer total
     */
    Integer total();

    /**
     * Contributors of the register.
     *
     * @return Contributors beneficiaries
     */
    Contributors beneficiaries();

    /**
     * Print the representation of the register with a specific media type.
     *
     * @param media Media media
     * @return String
     */
    String printTo(final Media media);

}
