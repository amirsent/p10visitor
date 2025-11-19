public class ExportToXmlVisitor implements Visitor {

    @Override
    public void visitDot(Dot dot) {
        System.out.println(
            "<dot x=\"" + dot.getX() + "\" y=\"" + dot.getY() + "\" />"
        );
    }

    @Override
    public void visitCircle(Circle circle) {
        System.out.println(
            "<circle x=\"" + circle.getX() +
            "\" y=\"" + circle.getY() +
            "\" radius=\"" + circle.getRadius() + "\" />"
        );
    }

    @Override
    public void visitRectangle(Rectangle rectangle) {
        System.out.println(
            "<rectangle x=\"" + rectangle.getX() +
            "\" y=\"" + rectangle.getY() +
            "\" width=\"" + rectangle.getWidth() +
            "\" height=\"" + rectangle.getHeight() + "\" />"
        );
    }
}