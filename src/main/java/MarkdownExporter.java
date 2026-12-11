import java.util.ArrayList;
import java.util.List;

public class MarkdownExporter implements DocumentVisitor {
    private final List<String> blocks = new ArrayList<>();

    public String export(Document document) {
        blocks.clear();
        document.accept(this);
        
        // Empty blocks, such as the one of an empty list, are left out when joining
        blocks.removeIf(String::isEmpty);
        return String.join("\n\n", blocks);
    }

    @Override
    public void visit(Heading heading) {
        blocks.add("#".repeat(heading.getLevel()) + " " + heading.getText());
    }

    @Override
    public void visit(Paragraph paragraph) {
        blocks.add(paragraph.getText());
    }

    @Override
    public void visit(Image image) {
        blocks.add("![" + image.getAltText() + "](" + image.getUrl() + ")");
    }

    @Override
    public void visit(BulletList list) {
        List<String> lines = new ArrayList<>();
        for (String item : list.getItems()) {
            lines.add("- " + item);
        }
        blocks.add(String.join("\n", lines));
    }
}
