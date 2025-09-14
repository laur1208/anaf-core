package ro.anaf.api;

/**
 * Contributor model of the anaf API.
 * 
 * @since 0.0.1
 */
public interface Contributor {

    /**
     * Last name of the contributor.
     * 
     * @return String last name
     */
    String lastName();

    /**
     * First name of the contributor.
     * 
     * @return String first name
     */
    String firstName();

    /**
     * Father's initial of the contributor.
     * 
     * @return String father's initial
     */
    String fatherInitial();

    /**
     * Address of the contributor.
     * 
     * @return String address
     */
    String address();

    /**
     * Phone number of the contributor.
     * 
     * @return String phone number
     */
    String phone();

    /**
     * Email of the contributor.
     * 
     * @return String email
     */
    String email();

    /**
     * CNP of the contributor.
     * 
     * @return String CNP
     */
    String cnp();

    /**
     * Position of the contributor in the register.
     * 
     * @return Integer position
     */
    Integer position();

    /**
     * Entity upon which the contributor makes the contribution.
     * 
     * @return Entity entity
     */
    Entity entity();

    /**
     * XML representation of the contributor.
     * 
     * @return String XML representation
     */
    String xml();

}
