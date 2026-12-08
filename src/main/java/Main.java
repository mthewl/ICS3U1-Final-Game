import zero.Key;
import zero.Color;
import zero.GameApp;
import zero.ui.Button;
import zero.ui.Label;
import zero.ui.Row;
import zero.Key;

public class Main extends GameApp {
    private Player player;

    @Override public void settings(){ 
        padding(20);
        size(640, 480);
    }

    @Override public void setup()
    {
        player = new Player(50, 40);
    }

    @Override public void update(double seconds)
    {
        int positionX = 0;
        int positionY = 0;
        player.update(positionX, positionY, seconds, width(), height());
    }

    @Override public void draw()
    {
        background(Color.rgb(0, 0, 0));
        player.drawPlayer(this);
    }

    public static void main(String[] args) { launch(args); }
}