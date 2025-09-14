package ro.anaf.api;

/**
 * Entity input data structure.
 *
 * @since 0.0.1
 * 
 * @param check      Check flag (1 or 0).
 * @param name       Name of the entity.
 * @param cui        Unique identifier (CUI) of the entity.
 * @param account    Account number of the entity.
 * @param percentage Percentage value associated with the entity.
 * @param years      Validity period in years.
 * @param agreement  Agreement flag (1 or 0), defaults to 0 if not provided.
 */
public record EntityInput(
        Integer check,
        String name,
        String cui,
        String account,
        double percentage,
        Integer years,
        Integer agreement
) implements Entity {

    /**
     * Constructor with default agreement value of 0.
     *
     * @param check      Check flag (1 or 0).
     * @param name       Name of the entity.
     * @param cui        Unique identifier (CUI) of the entity.
     * @param account    Account number of the entity.
     * @param percentage Percentage value associated with the entity.
     * @param years      Validity period in years.
     */
    public EntityInput(
            final Integer check,
            final String name,
            final String cui,
            final String account,
            final double percentage,
            final Integer years
    ) {
        this(check, name, cui, account, percentage, years, 0);
    }

    @Override
    public String xml() {
        return new XmlMedia("bursa_entit")
                .with("bifa_entitate", this.check.toString())
                .with("den_entitate", this.name)
                .with("cif_entitate", this.cui)
                .with("cont_entitate", this.account)
                .with("procent", String.valueOf(this.percentage))
                .with("valabilitate_distribuire", this.years.toString())
                .with("acord", this.agreement.toString())
                .value();
    }
}
