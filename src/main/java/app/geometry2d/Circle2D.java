package app.geometry2d;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Shape;

public class Circle2D extends Shape2D {
    private final double radius;
    public Circle2D(double x,double y,double r,Color c){ super(x,y,c); this.radius=r; }
    public double getRadius(){return radius;}
    @Override public Shape toJavaFXShape(){
        Circle c = new Circle(0,0,radius,color);
        c.setTranslateX(x); c.setTranslateY(y);
        return c;
    }
}