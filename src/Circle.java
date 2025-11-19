public class Circle implements Shape {
    private int x;
    private int y;
    private int radius;

    public Circle(int x, int y, int radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getRadius() { return radius; }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitCircle(this);
    }

    @Override
    public void draw() {
        System.out.println("Рисуем круг с центром (" + x + ", " + y + ") и радиусом " + radius);
    }
}