import zero.Color;
import zero.GameApp;

public class Cookers {
    private double x;
    private double y;
    private String type;

    public Cookers(double x, double y, String type){
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public boolean touches(Player player){
        return (player.touches(x, y, 20));
    }

    public void drawCook(GameApp app){
        app.fill(Color.rgb(81, 255, 75));
        app.rect(x, y, 20, 20);
    }
}
