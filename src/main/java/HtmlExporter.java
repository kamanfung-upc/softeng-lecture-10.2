import java.util.ArrayList;
import java.util.List;

public class HtmlExporter implements DocumentVisitor {
    private final List<String> blocks = new ArrayList<>();

    public String export(Document document) {
        blocks.clear();
        document.accept(this);
        return String.join("\n", blocks);
    }

    @Override
    public void visit(Heading heading) {
        int level = heading.getLevel();
        blocks.add("<h" + level + ">" + heading.getText() + "</h" + level + ">");
    }

    @Override
    public void visit(Paragraph paragraph) {
        blocks.add("<p>" + paragraph.getText() + "</p>");
    }

    @Override
    public void visit(Image image) {
        blocks.add("<img src=\"" + image.getUrl() + "\" alt=\"" + image.getAltText() + "\">");
    }

    @Override
    public void visit(BulletList list) {
        StringBuilder html = new StringBuilder("<ul>\n");
        for (String item : list.getItems()) {
            html.append("  <li>").append(item).append("</li>\n");
        }
        html.append("</ul>");
        blocks.add(html.toString());
    }
}
