package app.geometry2d;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;

public abstract class Shape2D {
    protected double x, y;
    protected Color color;
    public Shape2D(double x, double y, Color color){ this.x=x; this.y=y; this.color=color; }
    public double getX(){return x;} public double getY(){return y;}
    public void setX(double x){this.x=x;} public void setY(double y){this.y=y;}
    public Color getColor(){return color;} public void setColor(Color c){this.color=c;}
    public abstract Shape toJavaFXShape();
}