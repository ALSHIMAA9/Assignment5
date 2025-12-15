public class tringleinterface implements  shapeInterface{
    private int base;
    private int height;
    private String color;
    public tringleinterface(String color,int base, int height) {
        this.base = base;
        this.height = height;
        this.color=color;
    }

    @Override
    public double getArea() {
        return (0.5*height*base);
    }

    @Override
    public String toString() {
        return "tringleinterface{" +
                "base=" + base +
                ", height=" + height +
                '}';
    }

    @Override
    public String getcolor() {
        return color;
    }
}
