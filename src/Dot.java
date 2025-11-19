public class Dot implements Shape {
    private int x;
    private int y;

    public Dot(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitDot(this);
    }

    @Override
    public void draw() {
        System.out.println("Рисуем точку в (" + x + ", " + y + ")");
    }
}