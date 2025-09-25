package ro.anaf.api;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Implementation of the Register model.
 *
 * @since 0.0.1
 *
 * @param number
 * @param date
 * @param month
 * @param year
 * @param entityName
 * @param cui
 * @param total
 * @param storage
 */
public record StoredRegister(
        Integer number,
        LocalDateTime date,
        Integer month,
        Integer year,
        String entityName,
        String cui,
        Integer total,
        Storage storage
) implements Register {

    @Override
    public Contributors beneficiaries() {
        return this.storage.beneficiaries().ofEntity(cui);
    }

    @Override
    public String printTo(final Media media) {
        return media.nest("borderou230")
                .with("nr_borderou", this.number.toString())
                .with("data_borderou", this.date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy")))
                .with("luna", this.month.toString())
                .with("an", this.year.toString())
                .with("totalPlata_A", this.total.toString())
                .with("den", this.entityName)
                .with("cui", this.cui)
                .with("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance")
                .with("xsi:schemaLocation", "mfp:anaf:dgti:b230:declaratie:v1 B230.xsd")
                .with("xmlns", "mfp:anaf:dgti:b230:declaratie:v1")
                .value();
    }

//    @Override
//    public String xml() {
//        return "<?xml version=\"1.0\"?>" +
//                "<borderou230> " +
//                "nr_borderou=\"" + this.number + "\" " +
//                "data_borderou=\"" + this.date + "\" " +
//                "luna=\"" + this.month + "\" " +
//                "an=\"" + this.year + "\" " +
//                "totalPlata_A=\"" + this.total + "\" " +
//                "den=\"" + this.entityName + "\" " +
//                "cui=\"" + this.cui + "\" " +
//                "xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:schemaLocation=\"mfp:anaf:dgti:b230:declaratie:v1 B230.xsd\"\n" +
//                "\txmlns=\"mfp:anaf:dgti:b230:declaratie:v1\"> " +
//                this.beneficiaries().xml() +
//                "</borderou230>";
//    }
}