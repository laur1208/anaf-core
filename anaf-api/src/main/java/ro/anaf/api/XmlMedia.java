package ro.anaf.api;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * XML media implementation.
 * 
 * @since 0.0.1
 *
 * @param tag   XML tag name
 * @param attrs XML attributes
 */
public record XmlMedia(
        String tag,
        Map<String, String> attrs
) implements Media {

    /**
     * Primary constructor.
     * 
     * @param tag XML tag name
     */
    public XmlMedia (final String tag) {
        this(tag, new HashMap<>());
    }

    @Override
    public Media with(String head) {
        return null;
    }

    @Override
    public Media with(final String key, final String value) {
        final Map<String, String> attributes = new LinkedHashMap<>(this.attrs);
        attributes.put(key, value);
        return new XmlMedia(tag, attributes);
    }

    @Override
    public Media nest(String head) {
        return null;
    }

    @Override
    public String value() {
        final StringBuilder xml = new StringBuilder("<").append(tag).append(" ");
        for(final Map.Entry<String, String> entry : this.attrs.entrySet()) {
            xml.append(entry.getKey()).append("=\"").append(entry.getValue()).append("\" ");
        }
        return xml.append("</").append(tag).append(">").toString();
    }

}
