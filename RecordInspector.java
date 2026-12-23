
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class RecordInspector {
    public static void main(String[] args) throws Exception {

        if (args.length != 2) {
            System.out.println(
                "Usage: java RecordInspector <fhir.json> <ccda.xml>");
            return;
        }

        String json = Files.readString(Path.of(args[0]));

        Pattern pattern = Pattern.compile(
            "\\\"resourceType\\\"\\s*:\\s*\\\"([^\\\"]+)\\\"");

        Matcher matcher = pattern.matcher(json);
        Map<String, Integer> types = new TreeMap<>();

        while (matcher.find()) {
            types.merge(matcher.group(1), 1, Integer::sum);
        }

        System.out.println("FHIR resourceType occurrences: " + types);

        DocumentBuilderFactory factory =
            DocumentBuilderFactory.newInstance();

        factory.setNamespaceAware(true);
        factory.setFeature(
            "http://apache.org/xml/features/disallow-doctype-decl", true);
        factory.setFeature(
            XMLConstants.FEATURE_SECURE_PROCESSING, true);
        factory.setExpandEntityReferences(false);

        Document document = factory.newDocumentBuilder()
            .parse(Path.of(args[1]).toFile());

        NodeList sections = document.getElementsByTagNameNS(
            "urn:hl7-org:v3", "section");

        System.out.println("C-CDA sections found: " + sections.getLength());

        for (int i = 0; i < sections.getLength(); i++) {
            Element section = (Element) sections.item(i);

            NodeList titles = section.getElementsByTagNameNS(
                "urn:hl7-org:v3", "title");

            if (titles.getLength() > 0) {
                System.out.println(
                    "- " + titles.item(0).getTextContent().trim());
            }
        }
    }
}
