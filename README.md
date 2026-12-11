# Visitor Pattern - Document Exporter

## 1. Class diagram

![Class diagram](docs/class-diagram.drawio.png)

## 2. Participants of the Visitor pattern

| Participant | Class | Responsibility |
|---|---|---|
| Visitor | `DocumentVisitor` | it declares one `visit` method for each concrete element. |
| ConcreteVisitor | `HtmlExporter`, `MarkdownExporter`, `DocumentStatisticsVisitor` | they implement each `visit` method, the exporters build one block of text per element and join the blocks in `export`, and the statistics visitor counts the elements. |
| Element | `DocumentElement` | it declares `accept(DocumentVisitor)`. |
| ConcreteElement | `Heading`, `Paragraph`, `Image`, `BulletList` | they keep their data and implement `accept` with `visitor.visit(this)`. |
| ObjectStructure | `Document` | it keeps the elements in insertion order and passes the visitor to each of them in `accept`. |

## 3. Double dispatch and new operations

`Document.accept(visitor)` calls `element.accept(visitor)` on each element, and Java chooses the `accept` of the concrete element at runtime. Inside it, the compiler chooses the overload of `visitor.visit(this)` and Java runs that method on the actual visitor. The code that runs depends on both the element and the visitor, without using `instanceof`.

Adding a new operation requires a new class that implements `DocumentVisitor`. `Document` and the elements only know the interface, so they do not change. `DocumentStatisticsVisitor` was added in this way, without changing `Document`, the elements or the exporters.

## 4. Adding a new element type

Adding a new element type requires a new class that implements `DocumentElement`, a new `visit` method in `DocumentVisitor`, and that method in `HtmlExporter`, `MarkdownExporter` and `DocumentStatisticsVisitor`. `Document` does not change. For this reason Visitor fits when the element types are stable and the operations change more often.

## 5. How to run

```
mvn test
java -cp target/classes Main
```
