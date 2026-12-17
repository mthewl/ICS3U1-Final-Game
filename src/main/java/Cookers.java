import zero.Color;
import zero.GameApp;
import zero.ImageRegion;

public class Cookers {
    private double x;
    private double y;

    private String type;

    private ImageRegion image;

    public Cookers(double x, double y, String type, GameApp app, String imageString){
        var ingredientsSprite = app.loadImage(imageString);
        image = app.imageRegion(ingredientsSprite, 0, 0, 60, 60);
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public boolean touches(Player player){
        return (player.touches(x, y, 25));
    }

    public void drawCook(GameApp app){
        //app.fill(Color.rgb(81, 255, 75));
        //app.rect(x, y, 20, 20);
        app.image(image, x - 50, y - 20);
    }
}
