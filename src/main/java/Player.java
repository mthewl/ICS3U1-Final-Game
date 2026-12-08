import zero.Color;
import zero.GameApp;

public class Player {
    private double x;
    private double y;
    private final double speed = 24;
    private final int size = 30;

    public Player(double x, double y){
        this.x = x;
        this.y = y;
    }

    public void update(int horizontal, int vertical, 
        double seconds, double canvasWidth, double canvasHeight) {
        x += horizontal * speed * seconds;
        y += vertical * speed * seconds;
        x = Math.max(0, Math.min(x, canvasWidth - size));
        y = Math.max(0, Math.min(y, canvasHeight - size));
    }

    public void drawPlayer(GameApp app){
        app.fill(Color.rgb(249, 1, 32));
        app.rect(x, y, x + size, y + size);

    }
}
