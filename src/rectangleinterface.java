public class rectangleinterface implements shapeInterface {

    private int lenght;
    private  int width;
    private String color;
    public rectangleinterface( String color,int lenght, int width) {
        this.lenght = lenght;
        this.width = width;
        this.color=color;
    }

    @Override
    public double getArea() {
        return  (lenght*width);
    }

    @Override
    public String toString() {
        return "rectangleinterface{" +
                "lenght=" + lenght +
                ", width=" + width +
                '}';
    }

    @Override
    public String getcolor() {
        return color;
    }
}
