import zero.Color;
import zero.GameApp;
import zero.ImageRegion;

public class Ingredients {
    private double x;
    private double y;
    private String type;
    
    private double imageX;
    private double imageY;

    private ImageRegion image;

    public Ingredients(double x, double y, String type, GameApp app, String imageString, double imX, double imY){
        var ingredientsSprite = app.loadImage(imageString);
        image = app.imageRegion(ingredientsSprite, 0, 0, 60, 60);
        this.x = x;
        this.y = y;
        imageX = imX;
        imageY = imY;
        this.type = type;
    }

    public boolean touches(Player player){
        return (player.touches(x, y, 25));
    }

    public String getType(){
        return type;
    }

    public void drawIngredient(GameApp app){
        //app.fill(Color.rgb(255, 0, 0));
        //app.rect(x, y, 20, 20);
        app.image(image, x - imageX, y - imageY);
    }
}
