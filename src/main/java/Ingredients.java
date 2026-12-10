import zero.Color;
import zero.GameApp;
import zero.Key;

public class Ingredients {
    private double x;
    private double y;
    private String type;

    public Ingredients(double x, double y, String type){
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public boolean touches(Player player){
        return (player.touches(x, y, 20));
    }

    public String getType(){
        return type;
    }

    public void drawIngredient(GameApp app){
        app.fill(Color.rgb(255, 0, 0));
        app.rect(x, y, 20, 20);
    }
}
