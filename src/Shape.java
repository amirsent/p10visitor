public interface Shape {
    void accept(Visitor visitor);
    void draw(); // допустим, функция, характерная для фигуры
}