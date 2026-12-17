import zero.Color;
import zero.GameApp;
import zero.ImageRegion;

public class Timer {
    private double x;
    private double y;

    private double timer;
    private ImageRegion image;
    private double timerCooldown = 10;

    public Timer(double x, double y, double time, GameApp app){
        var ingredientsSprite = app.loadImage("/clock.png");
        image = app.imageRegion(ingredientsSprite, 0, 0, 60, 60);
        this.x = x;
        this.y = y;
        timer = time;
    }

    public void resetTime(int time){
        timer = time;
    }

    public double getTime(){
        return timer;
    }

    public void changeTime(double decrement, double seconds){
        timer -= decrement * seconds;
        if (!canChangeRate()){
            timerCooldown -= decrement * seconds;
        }
    }

    public boolean canChangeRate(){
        return timerCooldown <= 0;
    }

    public boolean touches(Player player){
        return (player.touches(x, y, 25));
    }

    public void setCooldown(){
        timerCooldown = 10;
    }

    public void drawTimer(GameApp app){
        //app.fill(Color.rgb(90, 103, 239));
        //app.rect(x, y, 20, 20);
        app.image(image, x - 40, y - 25);
    }
}
