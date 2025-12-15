public class Rectangle extends shape {
    private int length;
    private int width;

     Rectangle(String color,int length, int width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        return (length*width);
    }

    @Override
    public String toString() {
        return super.toString()+ "rectangle{" +
                "length=" + length +
                ", width=" + width +
                '}';
    }
}
