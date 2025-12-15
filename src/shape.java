 abstract public class shape {
    private String color;

     public shape(String color) {
         this.color = color;
     }

     public abstract double getArea();

     @Override
     public String toString() {
         return "shape{" +
                 "color=" + color +
                 '}';
     }
 }
