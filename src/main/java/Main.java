import zero.Key;
import zero.Color;
import zero.GameApp;
import zero.ui.Button;
import zero.ui.Label;
import zero.ui.Row;
import zero.Key;
import zero.ImageRegion;

public class Main extends GameApp {
    private Player player;
    private Table table;
    private final int playerSpeed = 7;
    private final double playerGlide = 0.9;
    private double horizontalSpeed = 0;
    private double verticalSpeed = 0;

    private Label nextDish;

    private int[] breakfastToCook = new int[7];
    private int breakfastItemId = 0;
    private String[] inventory = {"",""}; 
    private int itemCount = 0;
    private String currentDish = "";
    private int dishesCooked = 0;

    private Ingredients[] items;
    private Cookers[] cooks;
    private Plates[] plates;
    private Trashcan trash;

    private String dishName = "";

    private ImageRegion panImage;

    @Override public void settings(){ 
        padding(20);
        size(640, 480);
        title("It's Time for Breakfast");
    }

    @Override public void setup()
    {
        var resetButton = new Button("RESET");
        resetButton.onClick(() -> restart());
        controls(new Row(12, resetButton));
        nextDish = new Label("");
        restart();
    }

    public void restart(){
        player = new Player(50, 40);
        table = new Table(450, 160, 100, 200);
        items = new Ingredients[] {
            new Ingredients(110, 135, "Raw Eggs"),
            new Ingredients(190, 135, "Raw Bacon"),
            new Ingredients(270, 135, "Frozen Waffles"),
            new Ingredients(320, 195, "Pancake Mix"),
            new Ingredients(320, 255, "Cooking Oil"),
            new Ingredients(320, 325, "Butter"),
        };
        cooks = new Cookers[] {
            new Cookers(70, 180, "Pan"),
            new Cookers(70, 250, "Toaster")
        };
        plates = new Plates[] {
            new Plates(450, 180),
            new Plates(450, 250),
            new Plates(450, 320),
            new Plates(530, 180),
            new Plates(530, 250),
            new Plates(530, 320)
        };
        for (int i = 0; i < breakfastToCook.length; i++)
        {
            breakfastToCook[i] = (int)(Math.random() * 4) + 1;
        }
        trash = new Trashcan(30, 320);

        var panSprite = loadImage("/pan.png");
        panImage = imageRegion(panSprite, 0, 0, 60, 60);

        showGame();
    }

    @Override public void update(double seconds)
    {
        double positionX = 0;
        double positionY = 0;

        if (keyDown(Key.RIGHT)) {horizontalSpeed = playerSpeed;}
        if (keyDown(Key.LEFT)) {horizontalSpeed = -1 * playerSpeed;}

        if (keyDown(Key.UP)) {verticalSpeed = -1 * playerSpeed;}
        if (keyDown(Key.DOWN)) {verticalSpeed = playerSpeed;}

        horizontalSpeed = horizontalSpeed * playerGlide;
        verticalSpeed = verticalSpeed * playerGlide;
        positionX = horizontalSpeed * playerGlide;
        positionY = verticalSpeed * playerGlide;

        player.update(positionX, positionY, seconds, width(), height());
        if ((itemCount < 2) && (currentDish.equals(""))){
            for (Ingredients i: items)
            if ((i.touches(player)) && (keyPressed(Key.SPACE))){
                inventory[itemCount] = i.getType();
                itemCount++;
            }
        }
        if (trash.touches(player) && keyPressed(Key.SPACE)){
            resetInventory();
            currentDish = "";
        }
        if (cooks[0].touches(player) && keyPressed(Key.SPACE)){//pan
            if (hasItem(inventory, "Raw Bacon") && hasItem(inventory, "Cooking Oil")){
                resetInventory();
                currentDish = "Bacon";
            }
            if (hasItem(inventory, "Raw Eggs") && hasItem(inventory, "Butter")){
                resetInventory();
                currentDish = "Eggs";
            }
            if (hasItem(inventory, "Pancake Mix") && hasItem(inventory, "Cooking Oil")){
                resetInventory();
                currentDish = "Pancakes";
            }
        }
        if (cooks[1].touches(player) && keyPressed(Key.SPACE)){//toaster
            if (inventory[0].equals("Frozen Waffles") && inventory[1].equals("")){
                resetInventory();
                currentDish = "Waffles";
            }
        }

        if (!(currentDish.equals(""))){
            for (Plates i: plates){
                if ((i.touches(player)) && (keyPressed(Key.SPACE)) && !(i.getOccupied()) && (currentDish.equals(dishName))){
                    i.setOccupied(true);
                    currentDish = "";
                    breakfastItemId++;
                    dishesCooked++;
                }
            }
        }
    }

    public void resetInventory(){
        inventory[0] = "";
        inventory[1] = "";
        itemCount = 0;
    }

    public boolean hasItem(String[] itemList, String check){
        for (int i = 0; i < itemList.length; i++) {
            if (itemList[i].equals(check))
            {
                return true;
            }
        }
        return false;
    }

    @Override public void draw()
    {
        String ingredients = "";
        background(Color.rgb(0, 0, 0));

        if (player.getPosition()[1] > 160) {
            table.drawTable(this);
        }

        player.drawPlayer(this);

        if (player.getPosition()[1] < 160 + table.getHeight()) {
            table.drawTable(this);
        }

        for (Ingredients i: items){
            i.drawIngredient(this);
        }

        for (Cookers i: cooks){
            i.drawCook(this);
        }

        for (Plates i: plates){
            i.drawPlates(this);
        }

        image(panImage, 10, 160);

        trash.drawTrash(this);
          
        textSize(18);
        fill(Color.rgb(255, 255, 255));

        if (breakfastToCook[breakfastItemId] == 1){
            dishName = "Bacon";
        } else if (breakfastToCook[breakfastItemId] == 2){
            dishName = "Eggs";
        } else if (breakfastToCook[breakfastItemId] == 3){
            dishName = "Pancakes";
        } else if (breakfastToCook[breakfastItemId] == 4){
            dishName = "Waffles";
        }
        text("Next Dish to Make: " + dishName, 20, 30);
        textSize(15);
        if (breakfastToCook[breakfastItemId] == 1){
            ingredients = "Raw Bacon, Cooking Oil\nInstructions: Cook in Pan";
        } else if (breakfastToCook[breakfastItemId] == 2){
            ingredients = "Raw Eggs, Butter\nInstructions: Cook in Pan";
        } else if (breakfastToCook[breakfastItemId] == 3){
            ingredients = "Pancake Mix, Cooking Oil\nInstructions: Cook in Pan";
        } else if (breakfastToCook[breakfastItemId] == 4){
            ingredients = "Frozen Waffles\nInstructions: Toast in Toaster";
        }
        text("Ingredients: " + ingredients, 20, 50);
        if (inventory[1].equals("")){
            text("Inventory " + itemCount + "/2 : " + inventory[0], 20, 460);
        } else {
            text("Inventory " + itemCount + "/2 : " + inventory[0] + ", " + inventory[1], 20, 460);
        }
         text("Current Dish: " + currentDish, 20, 475);
    }

    public static void main(String[] args) { launch(args); }
}