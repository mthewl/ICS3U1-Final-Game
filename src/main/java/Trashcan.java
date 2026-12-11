import zero.Color;
import zero.GameApp;

public class Trashcan {
    private double x;
    private double y;

    public Trashcan(double x, double y){
        this.x = x;
        this.y = y;
    }

    public boolean touches(Player player){
        return (player.touches(x, y, 20));
    }

    public void drawTrash(GameApp app){
        app.fill(Color.rgb(255, 75, 225));
        app.rect(x, y, 20, 20);
    }
}
