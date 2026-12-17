import zero.Color;
import zero.GameApp;
import zero.ImageRegion;

public class Trashcan {
    private double x;
    private double y;

    private ImageRegion image;

    public Trashcan(double x, double y, GameApp app){
        var ingredientsSprite = app.loadImage("/trashbin.png");
        image = app.imageRegion(ingredientsSprite, 0, 0, 60, 60);
        this.x = x;
        this.y = y;
    }

    public boolean touches(Player player){
        return (player.touches(x, y, 25));
    }

    public void drawTrash(GameApp app){
        //app.fill(Color.rgb(255, 75, 225));
        //app.rect(x, y, 20, 20);
        app.image(image, x - 30, y - 14);
    }
}
