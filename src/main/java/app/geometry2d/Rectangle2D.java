package app.geometry2d;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;

public class Rectangle2D extends Shape2D {
    private final double width, height;
    public Rectangle2D(double x,double y,double w,double h,Color c){ super(x,y,c); width=w; height=h; }
    @Override public Shape toJavaFXShape(){
        Rectangle r = new Rectangle(-width/2,-height/2,width,height);
        r.setFill(color); r.setTranslateX(x); r.setTranslateY(y);
        return r;
    }
}