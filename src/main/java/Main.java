import java.util.List;

public class Main {
    public static void main(String[] args) {
        Document document = new Document();
        document.add(new Heading("Design Patterns", 1));
        document.add(new Paragraph(
            "Design patterns provide reusable solutions."
        ));
        document.add(new Heading("Available patterns", 2));
        document.add(new BulletList(
            List.of("Observer", "Visitor", "Strategy")
        ));
        document.add(new Image("diagram.png", "Class diagram"));

        System.out.println("-- HTML --");
        System.out.println(new HtmlExporter().export(document));

        System.out.println("\n-- Markdown --");
        System.out.println(new MarkdownExporter().export(document));

        DocumentStatisticsVisitor statistics = new DocumentStatisticsVisitor();
        document.accept(statistics);

        System.out.println("\n-- Statistics -- ");
        System.out.println("Headings: " + statistics.getHeadings());
        System.out.println("Paragraphs: " + statistics.getParagraphs());
        System.out.println("Images: " + statistics.getImages());
        System.out.println("Lists: " + statistics.getLists());
        System.out.println("List items: " + statistics.getListItems());
        System.out.println("Total elements: " + statistics.getTotalElements());
    }
}
