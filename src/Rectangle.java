public class Rectangle implements Shape {
    private int x;
    private int y;
    private int width;
    private int height;

    public Rectangle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitRectangle(this);
    }

    @Override
    public void draw() {
        System.out.println("Рисуем прямоугольник с верхним левым углом (" + x + ", " + y + "), ширина = " + width + ", высота = " + height);
    }
}