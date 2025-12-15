public class Tringle extends shape{
    private int base;
    private int height;

    public Tringle(String color,int base, int height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return (0.5*base*height);
    }

    @Override
    public String toString() {
        return super.toString()+"tringle{" +
                "base=" + base +
                ", height=" + height +
                '}';
    }
}
