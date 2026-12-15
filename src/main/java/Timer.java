import zero.Color;
import zero.GameApp;

public class Timer {
    private double x;
    private double y;

    private int timer;

    public Timer(double x, double y, int time){
        this.x = x;
        this.y = y;
        timer = time;
    }

    public void resetTime(int time){
        timer = time;
    }

    public int getTime(){
        return timer;
    }

    public void changeTime(int decrement, double seconds){
        timer -= decrement * seconds;
    }

    public boolean touches(Player player){
        return (player.touches(x, y, 10));
    }

    public void drawTimer(GameApp app){
        app.fill(Color.rgb(90, 103, 239));
        app.rect(x, y, 10, 10);
    }
}
