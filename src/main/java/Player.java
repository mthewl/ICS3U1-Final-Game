import zero.Color;
import zero.GameApp;

public class Player {
    private double x;
    private double y;
    private final double speed = 24;
    private final int size = 30;

    public Player(double x, double y){
        this.x = x;
        this.y = y;
    }

    public double[] getPosition() {
        double[] positions = new double[2];
        positions[0] = x;
        positions[1] = y;
        return positions;
    }

    public void collisionRect(double leftX, double rightX, double topY, double bottomY, double lastX, double lastY) {
        if ((x + size > leftX) && (x < rightX) && (y + size > topY) && (y < bottomY)) {
            x = lastX;
        }

        if ((x + size > leftX) && (x < rightX) && (y + size > topY) && (y < bottomY)) {
            y = lastY;
        }
    }

    //update controls the player's movements
    public void update(double horizontal, double vertical, double seconds, double canvasWidth, double canvasHeight) {
        double lastX = x;
        double lastY = y;
        
        
        x += horizontal * speed * seconds;
        collisionRect(450, 550, 160, 360, lastX, lastY);
        collisionRect(324, 380, 0, 378, lastX, lastY);
        collisionRect(0, 380, 0, 152, lastX, lastY);
        collisionRect(0, 54, 0, 310, lastX, lastY);
        collisionRect(0, 42, 0, 345, lastX, lastY);
        collisionRect(0, 640, 0, 98, lastX, lastY);
        
        lastX = x;
        lastY = y;

        y += vertical * speed * seconds;
        collisionRect(450, 550, 160, 360, lastX, lastY);
        collisionRect(324, 380, 0, 378, lastX, lastY);
        collisionRect(0, 380, 0, 152, lastX, lastY);
        collisionRect(0, 54, 0, 310, lastX, lastY);
        collisionRect(0, 42, 0, 345, lastX, lastY);
        collisionRect(0, 640, 0, 98, lastX, lastY);


        x = Math.max(0, Math.min(x, canvasWidth - size));
        y = Math.max(0, Math.min(y, canvasHeight - size));
    }
    
    public boolean touches(double otherX, double otherY, double otherSize){
        return x + size >= otherX && x <= otherX + otherSize && y + size >= otherY && y <= otherY + otherSize;
    }

    public void drawPlayer(GameApp app){
        app.fill(Color.rgb(93, 175, 68));
        app.rect(x, y, size, size + 12);
        app.fill(Color.rgb(125, 224, 95));
        app.rect(x, y, size, size);
    }
}
