import zero.Color;
import zero.GameApp;
import zero.ImageRegion;

public class Timer {
    private double x;
    private double y;

    private double timer;
    private ImageRegion image;

    public Timer(double x, double y, double time){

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
    }

    public boolean touches(Player player){
        return (player.touches(x, y, 20));
    }

    public void drawTimer(GameApp app){
        app.fill(Color.rgb(90, 103, 239));
        app.rect(x, y, 20, 20);
    }
}
