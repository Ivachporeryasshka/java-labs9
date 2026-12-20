package app;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class CalculatorController {
    @FXML private TextField display;
    private double current = 0;
    private String operator = null;
    private boolean startNew = true;

    @FXML public void initialize() {
        display.setText("0");
        display.setEditable(false);
        display.sceneProperty().addListener((obs, oldS, newS) -> {
            if (newS != null) newS.setOnKeyPressed(this::handleKeyPress);
        });
    }

    private void handleKeyPress(KeyEvent e) {
        KeyCode c = e.getCode();
        if (c.isDigitKey()) appendDigit(c.getName().replace("DIGIT",""));
        else if (c==KeyCode.PERIOD||c==KeyCode.COMMA||c==KeyCode.DECIMAL) appendDot();
        else if (c==KeyCode.ADD) setOperator("+");
        else if (c==KeyCode.SUBTRACT) setOperator("-");
        else if (c==KeyCode.MULTIPLY) setOperator("*");
        else if (c==KeyCode.DIVIDE) setOperator("/");
        else if (c==KeyCode.ENTER||c==KeyCode.EQUALS) calculate();
        else if (c==KeyCode.ESCAPE||c==KeyCode.BACK_SPACE) clear();
    }

    @FXML private void onDigit0(){appendDigit("0");} @FXML private void onDigit1(){appendDigit("1");}
    @FXML private void onDigit2(){appendDigit("2");} @FXML private void onDigit3(){appendDigit("3");}
    @FXML private void onDigit4(){appendDigit("4");} @FXML private void onDigit5(){appendDigit("5");}
    @FXML private void onDigit6(){appendDigit("6");} @FXML private void onDigit7(){appendDigit("7");}
    @FXML private void onDigit8(){appendDigit("8");} @FXML private void onDigit9(){appendDigit("9");}
    @FXML private void onDot(){appendDot();}
    @FXML private void onPlus(){setOperator("+");} @FXML private void onMinus(){setOperator("-");}
    @FXML private void onMultiply(){setOperator("*");} @FXML private void onDivide(){setOperator("/");}
    @FXML private void onEquals(){calculate();} @FXML private void onClear(){clear();}
    @FXML private void onNegate(){negate();}

    private void appendDigit(String d){
        if(startNew){display.setText(d);startNew=false;}
        else{String t=display.getText();
            if(t.equals("0")&&!d.equals("0"))display.setText(d);
            else if(!t.equals("0"))display.setText(t+d);}
    }
    private void appendDot(){
        if(startNew){display.setText("0.");startNew=false;}
        else if(!display.getText().contains("."))display.setText(display.getText()+".");
    }
    private void negate(){
        if(startNew){display.setText("-");startNew=false;return;}
        String t=display.getText();
        if(t.equals("0")||t.equals("0."))return;
        display.setText(t.startsWith("-")?t.substring(1):"-"+t);
    }
    private void setOperator(String op){
        try{
            double v=Double.parseDouble(display.getText());
            if(operator!=null&&!startNew){current=compute(current,v,operator);display.setText(formatResult(current));}
            else current=v;
            operator=op;startNew=true;
        }catch(ArithmeticException ex){showError(ex.getMessage());}
        catch(NumberFormatException ex){showError("Некорректный ввод");}
    }
    private void calculate(){
        if(operator==null)return;
        try{
            double v=Double.parseDouble(display.getText());
            display.setText(formatResult(compute(current,v,operator)));
            operator=null;startNew=true;
        }catch(ArithmeticException ex){showError(ex.getMessage());}
        catch(NumberFormatException ex){showError("Некорректный ввод");}
    }
    private double compute(double a,double b,String op){
        return switch(op){
            case "+"->a+b; case "-"->a-b; case "*"->a*b;
            case "/"->{ if(b==0) throw new ArithmeticException("Деление на ноль!"); yield a/b; }
            default->b;
        };
    }
    private String formatResult(double v){
        if(v==Math.floor(v)&&!Double.isInfinite(v))return String.valueOf((long)v);
        return String.valueOf(v);
    }
    private void clear(){current=0;operator=null;startNew=true;display.setText("0");}
    private void showError(String msg){
        Alert a=new Alert(Alert.AlertType.ERROR);
        a.setTitle("Ошибка");a.setHeaderText(null);a.setContentText(msg);a.showAndWait();
        clear();
    }
}