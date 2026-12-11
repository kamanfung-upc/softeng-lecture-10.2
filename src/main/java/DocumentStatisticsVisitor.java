public class DocumentStatisticsVisitor implements DocumentVisitor {
    private int headings = 0;
    private int paragraphs = 0;
    private int images = 0;
    private int lists = 0;
    private int listItems = 0;

    @Override
    public void visit(Heading heading) {
        headings++;
    }

    @Override
    public void visit(Paragraph paragraph) {
        paragraphs++;
    }

    @Override
    public void visit(Image image) {
        images++;
    }

    @Override
    public void visit(BulletList list) {
        lists++;
        listItems += list.getItems().size();
    }

    public int getHeadings() { return headings; }
    public int getParagraphs() { return paragraphs; }
    public int getImages() { return images; }
    public int getLists() { return lists; }
    public int getListItems() { return listItems; }
    public int getTotalElements() { return headings + paragraphs + images + lists; }
}
