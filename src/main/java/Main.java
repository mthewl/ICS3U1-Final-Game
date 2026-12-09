import zero.Key;
import zero.Color;
import zero.GameApp;
import zero.ui.Button;
import zero.ui.Label;
import zero.ui.Row;
import zero.Key;

public class Main extends GameApp {
    private Player player;
    private final int playerSpeed = 7;
    private final double playerGlide = 0.9;
    private double horizontalSpeed = 0;
    private double verticalSpeed = 0;

    @Override public void settings(){ 
        padding(20);
        size(640, 480);
        title("It's Time for Breakfast");
    }

    @Override public void setup()
    {
        var resetButton = new Button("RESET");
        resetButton.onClick(() -> restart());
        controls(new Row(12, resetButton));
        restart();
    }

    public void restart(){
        player = new Player(50, 40);
    }

    @Override public void update(double seconds)
    {
        double positionX = 0;
        double positionY = 0;

        if (keyDown(Key.RIGHT)) {horizontalSpeed = playerSpeed;}
        if (keyDown(Key.LEFT)) {horizontalSpeed = -1 * playerSpeed;}

        if (keyDown(Key.UP)) {verticalSpeed = -1 * playerSpeed;}
        if (keyDown(Key.DOWN)) {verticalSpeed = playerSpeed;}

        horizontalSpeed = horizontalSpeed * playerGlide;
        verticalSpeed = verticalSpeed * playerGlide;
        positionX = horizontalSpeed * playerGlide;
        positionY = verticalSpeed * playerGlide;

        player.update(positionX, positionY, seconds, width(), height());
    }

    @Override public void draw()
    {
        background(Color.rgb(0, 0, 0));
        player.drawPlayer(this);
    }

    public static void main(String[] args) { launch(args); }
}