package ro.anaf.api;

/**
 * Media represented as XML.
 *
 * @since 0.0.1
 */
public final class ToXml implements Media {

    /**
     * The actual xml string.
     */
    private final StringBuilder xml;

    /**
     * Head of the xml.
     */
    private final String head;

    public ToXml() {
        this.xml = new StringBuilder("<?xml version=\"1.0\"?>");
        this.head = "<?xml version=\"1.0\"?>";
    }

    /**
     * Secondary constructor.
     *
     * @param head String head
     */
    public ToXml(final String head) {
        this(
                new StringBuilder("<").append(head),
                head
        );
    }

    /**
     * Primary constructor.
     *
     * @param xml  StringBuilder xml
     * @param head String head
     */
    private ToXml(final StringBuilder xml, final String head) {
        this.xml = xml;
        this.head = head;
    }

    @Override
    public Media with(final String body) {
        return new ToXml(
                this.xml.append("> ").append(body),
                head
        );
    }

    @Override
    public Media with(final String key, final String value) {
        return new ToXml(
                xml.append(" ")
                        .append(key)
                        .append("=\"")
                        .append(value)
                        .append("\""),
                head
        );
    }

    @Override
    public Media nest(final String head) {
        return new ToXml(
                head
        );
    }

    @Override
    public String value() {
        return xml.append("></").append(head).append(">").toString();
    }
}
