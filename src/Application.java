import java.util.ArrayList;
import java.util.List;

public class Application {
    private List<Shape> shapes = new ArrayList<>();

    public void addShape(Shape shape) {
        shapes.add(shape);
    }

    public void export(Visitor visitor) {
        for (Shape shape : shapes) {
            shape.accept(visitor);
        }
    }

    public static void main(String[] args) {
        Application app = new Application();
        app.addShape(new Dot(5, 10));
        app.addShape(new Circle(2, 3, 4));
        app.addShape(new Rectangle(0, 0, 10, 20));

        System.out.println("Экспорт в XML:");
        app.export(new ExportToXmlVisitor());

        System.out.println("\nЭкспорт в JSON:");
        app.export(new ExportToJsonVisitor());
    }
}
