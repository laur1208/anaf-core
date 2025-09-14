package ro.anaf.api;

public record EntityInput(
        Integer check,
        String name,
        String cui,
        String account,
        double percentage,
        Integer years,
        Integer agreement
) implements Entity {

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
