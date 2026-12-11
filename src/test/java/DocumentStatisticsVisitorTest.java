import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentStatisticsVisitorTest {

    @Test
    void mixedDocument() {
        Document document = new Document();
        document.add(new Heading("Design Patterns", 1));
        document.add(new Paragraph("Design patterns provide reusable solutions."));
        document.add(new Heading("Available patterns", 2));
        document.add(new BulletList(List.of("Observer", "Visitor", "Strategy")));
        document.add(new Image("diagram.png", "Class diagram"));

        DocumentStatisticsVisitor statistics = new DocumentStatisticsVisitor();
        document.accept(statistics);

        assertEquals(2, statistics.getHeadings());
        assertEquals(1, statistics.getParagraphs());
        assertEquals(1, statistics.getImages());
        assertEquals(1, statistics.getLists());
        assertEquals(3, statistics.getListItems());
        assertEquals(5, statistics.getTotalElements());
    }

    @Test
    void emptyDocument() {
        DocumentStatisticsVisitor statistics = new DocumentStatisticsVisitor();
        new Document().accept(statistics);

        assertEquals(0, statistics.getHeadings());
        assertEquals(0, statistics.getParagraphs());
        assertEquals(0, statistics.getImages());
        assertEquals(0, statistics.getLists());
        assertEquals(0, statistics.getListItems());
        assertEquals(0, statistics.getTotalElements());
    }
}
