package ro.anaf.api;

/**
 * Stored contributor details.
 *
 * @since 0.0.1
 */
public record StoredContributor(
        String lastName,
        String firstName,
        String fatherInitial,
        String address,
        String phone,
        String email,
        String cnp,
        Integer position,
        Entity entity
) implements Contributor {

    @Override
    public String printTo(final Media media) {
        return media.nest("declaratie230")
                .with("nume_c", this.lastName)
                .with("initiala_c", this.fatherInitial)
                .with("prenume_c", this.lastName)
                .with("adresa_c", this.address)
                .with("telefon_c", this.phone)
                .with("email_c", this.email)
                .with("cif_c", this.cnp)
                .with("nr_poz", this.position.toString())
                .nest("bursa_entit")
                .with(entity.printTo(media))
                .value();
    }
}
