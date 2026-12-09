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
    //update controls the player's movements
    public void update(double horizontal, double vertical, double seconds, double canvasWidth, double canvasHeight) {
        x += horizontal * speed * seconds;
        y += vertical * speed * seconds;
        x = Math.max(0, Math.min(x, canvasWidth - size));
        y = Math.max(0, Math.min(y, canvasHeight - size));
    }

    public void drawPlayer(GameApp app){
        app.fill(Color.rgb(93, 175, 68));
        app.rect(x, y, size, size + 12);
        app.fill(Color.rgb(125, 224, 95));
        app.rect(x, y, size, size);
    }
}
