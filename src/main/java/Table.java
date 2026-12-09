import zero.Color;
import zero.GameApp;

public class Table {
    private double x;
    private double y;

    private int width;
    private int height;

    public Table(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;

        this.width = width;
        this.height = height;
    }

    public int getHeight(){
        return height;
    }

    public void drawTable(GameApp app) {
        app.fill(Color.rgb(67, 51, 28));
        app.rect(x + 8, y + 10, 10, height + 8);
        app.rect(x + width - 18, y + 10, 10, height + 8);

        app.fill(Color.rgb(88, 66, 36));
        app.rect(x, y, width, height + 5);        
        app.fill(Color.rgb(113, 87, 51));
        app.rect(x, y, width, height);
    }
}
