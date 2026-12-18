import zero.Key;
import zero.Color;
import zero.GameApp;
import zero.ui.Button;
import zero.ui.Label;
import zero.ui.Row;
import zero.Key;

import java.util.ArrayList;
import java.util.Random;

public class Main extends GameApp {
    private Player player;
    private Table table;
    private final int playerSpeed = 7;
    private final double playerGlide = 0.9;
    private double horizontalSpeed = 0;
    private double verticalSpeed = 0;

    private boolean play = false;
    private Button navigation;

    Random random = new Random();

    private double initialTime = 4750;
    private double timerRate = 2;

    private Label nextDish;

    private int[] breakfastToCook = new int[7];
    private int breakfastItemId = 0;
    private ArrayList<String> inventory = new ArrayList<String>(); 
    private int itemCount = 0;
    private String currentDish = "";
    private int dishesCooked = 0;

    private Ingredients[] items;
    private Cookers[] cooks;
    private Plates[] plates;
    private Trashcan trash;
    private Timer timer;


    private String dishName = "";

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
        navigation = new Button("PLAY");
        navigation.onClick(this::switchScreen);
        controls(navigation);
        restart();
    }

    private void switchScreen() {
        play = !play;
    }

    public void restart(){
        player = new Player(100, 250);
        table = new Table(450, 160, 100, 200);
        items = new Ingredients[] {
            new Ingredients(110, 135, "Raw Eggs", this, "/egg.png", 20, 35),
            new Ingredients(190, 135, "Raw Bacon", this, "/bacon.png", 20, 38),
            new Ingredients(270, 135, "Frozen Waffles", this, "/waffles.png", 20, 40),
            new Ingredients(320, 195, "Pancake Mix", this, "/pancakemix.png", 10, 35),
            new Ingredients(320, 255, "Cooking Oil", this, "/oil.png", 10, 35),
            new Ingredients(320, 325, "Butter", this, "/butter.png", 10, 35),
        };
        cooks = new Cookers[] {
            new Cookers(50, 165, "Pan", this, "/pan.png"),
            new Cookers(50, 230, "Toaster", this, "/toaster.png")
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
        trash = new Trashcan(30, 320, this);
        timer = new Timer(50, 285, initialTime, this);
        timerRate = 2;
        showGame();
    }

    @Override public void update(double seconds)
    {
        if (!play) return;
        double positionX = 0;
        double positionY = 0;

        if (keyDown(Key.RIGHT)) {horizontalSpeed = playerSpeed;}
        if (keyDown(Key.LEFT)) {horizontalSpeed = -1 * playerSpeed;}

        if (keyDown(Key.UP)) {verticalSpeed = -1 * playerSpeed;}
        if (keyDown(Key.DOWN)) {verticalSpeed = playerSpeed;}

        if (timer.getTime() > 0){
            horizontalSpeed = horizontalSpeed * playerGlide;
            verticalSpeed = verticalSpeed * playerGlide;
            positionX = horizontalSpeed * playerGlide;
            positionY = verticalSpeed * playerGlide;
        }

        player.update(positionX, positionY, seconds, width(), height());
        if ((inventory.size() < 2) && (currentDish.equals(""))){
            for (Ingredients i: items)
            if ((i.touches(player)) && (keyPressed(Key.SPACE))){
                inventory.add(i.getType());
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
            if ((inventory.size() > 0) && inventory.get(0).equals("Frozen Waffles") && (inventory.size() < 2)){
                resetInventory();
                currentDish = "Waffles";
            }
        }

        if (timer.touches(player) && keyPressed(Key.SPACE) && (timerRate != 2)){
            timerRate = 2;
            timer.setCooldown();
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

        timer.changeTime(timerRate, seconds);

        if ((random.nextInt(200) == 1) && (timer.getTime() < initialTime - 15) && (timerRate == 2) && (timer.canChangeRate())){
            timerRate = 250;
        }
    }

    public void resetInventory(){
        inventory.clear();
        itemCount = 0;
    }

    public boolean hasItem(ArrayList<String> itemList, String check){
        for (int i = 0; i < itemList.size(); i++) {
            if (itemList.get(i).equals(check))
            {
                return true;
            }
        }
        return false;
    }

    @Override public void draw()
    {
        if (play){
            String ingredients = "";
            background(Color.rgb(0, 0, 0));

            fill(Color.rgb(121, 99, 67));
            rect(324, 118, 55, 279);
            rect(0, 118, 370, 55);
            rect(0, 118, 55, 210);


            fill(Color.rgb(183, 152, 106));
            rect(324, 98, 55, 279);
            rect(0, 98, 370, 55);
            rect(0, 98, 55, 210);

            trash.drawTrash(this);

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
            timer.drawTimer(this);  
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

            if (breakfastItemId >= 6){
                dishName = "You Win";
            }

            if (timer.getTime() <= 0) {
                dishName = "You Lose";
            }

            if (currentDish.equals("")){
                text("Next Dish to Make: " + dishName, 10, 30);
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
                text("Ingredients: " + ingredients, 10, 50);
            } else {
                if (currentDish.equals(dishName)){
                    text("Serve the Dish to an Empty Plate!", 10, 30);
                } else {
                    text("Wrong dish... Please discard the meal...", 10, 30);
                }
            }

            textSize(15);
            text("Current Dish: " + currentDish, 10, 475);
            if ((inventory.size() > 1)){
                text("Inventory " + itemCount + "/2 : " + inventory.get(0) + ", " + inventory.get(1), 10, 460);
            } else {
                if (inventory.size() > 0){
                    text("Inventory " + itemCount + "/2 : " + inventory.get(0), 10, 460);
                } else {
                    text("Inventory " + itemCount + "/2 : ", 10, 460);
                }
            }
            text("Time until Sunrise: ", 300, 30);
            fill(Color.rgb(151, 17, 17));
            rect(425, 19, 200, 12);
            if (timerRate != 2) {
                fill(Color.rgb(255, 120, 66));
            } else {
                fill(Color.rgb(255, 214, 66));
            }
            rect(425, 19, (int)(200 * (timer.getTime() / initialTime)), 12);
        } else {
            textSize(31);
            text("Press PLAY to Play", 10, 30);
        }
    }

    public static void main(String[] args) { launch(args); }
}