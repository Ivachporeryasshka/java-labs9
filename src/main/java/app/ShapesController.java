package app;
import app.geometry2d.Circle2D;
import app.geometry2d.Rectangle2D;
import app.geometry2d.Shape2D;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;
import javafx.scene.input.MouseButton;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ShapesController {
    @FXML private Pane canvas;
    private final List<Shape2D> shapes = new ArrayList<>();
    private final Random random = new Random();
    private Shape2D dragged = null;
    private double sx, sy, ox, oy;

    private Color rc(){ return Color.rgb(random.nextInt(256),random.nextInt(256),random.nextInt(256)); }

    @FXML private void addCircle(){
        double w=Math.max(canvas.getWidth(),200), h=Math.max(canvas.getHeight(),200);
        double r=20+random.nextDouble()*40;
        double x=r+random.nextDouble()*(w-2*r), y=r+random.nextDouble()*(h-2*r);
        Circle2D c=new Circle2D(x,y,r,rc()); shapes.add(c);
        Shape fx=c.toJavaFXShape(); attach(fx,c); canvas.getChildren().add(fx);
    }
    @FXML private void addRectangle(){
        double w=Math.max(canvas.getWidth(),200), h=Math.max(canvas.getHeight(),200);
        double rw=40+random.nextDouble()*80, rh=40+random.nextDouble()*80;
        double x=rw/2+random.nextDouble()*(w-rw), y=rh/2+random.nextDouble()*(h-rh);
        Rectangle2D r=new Rectangle2D(x,y,rw,rh,rc()); shapes.add(r);
        Shape fx=r.toJavaFXShape(); attach(fx,r); canvas.getChildren().add(fx);
    }
    private void attach(Shape fx, Shape2D s){
        fx.setOnMousePressed(e->{
            if(e.getButton()==MouseButton.PRIMARY){
                dragged=s; sx=e.getSceneX(); sy=e.getSceneY(); ox=s.getX(); oy=s.getY();
                fx.toFront();
            } else if(e.getButton()==MouseButton.SECONDARY){
                Color c=rc(); s.setColor(c); fx.setFill(c);
            }
            e.consume();
        });
        fx.setOnMouseDragged(e->{
            if(dragged==s){
                double nx=ox+(e.getSceneX()-sx), ny=oy+(e.getSceneY()-sy);
                s.setX(nx); s.setY(ny); fx.setTranslateX(nx); fx.setTranslateY(ny);
            }
            e.consume();
        });
        fx.setOnMouseReleased(e->dragged=null);
    }
}