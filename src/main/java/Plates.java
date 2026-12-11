import zero.Color;
import zero.GameApp;

public class Plates {
    private double x;
    private double y;
    private boolean isOccupied = false;

    public Plates(double x, double y){
        this.x = x;
        this.y = y;
    }

    public boolean touches(Player player){
        return (player.touches(x - 10, y - 10, 40));
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public boolean getOccupied(){
        return isOccupied;
    }

    public void drawPlates(GameApp app){
        if (isOccupied){
            app.fill(Color.rgb(158, 139, 139));
        } else {
            app.fill(Color.rgb(255, 255, 255));
        }
        app.rect(x, y, 20, 20);
    }
}
