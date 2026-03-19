import ecs100.*; // import the ecs100 library
import java.awt.Color; // note the capitalisation and spelling
/**
 * Drawing the Italy flag
 *
 * @author Bianca
 * @version 17/03/26
 */

public class Italy
{
    // Fields
    private final double LEFT = 100.0; // horizontal centre
    private final double TOP = 100.0; // vertical centre
    
    private final double WIDTH = 100.0; // stripe width
    private final double HEIGHT = 150.0; // stripe height
    
    /**
     * Constructor for Flags GUI
     */
    public Italy() {
        // boiler plate code
        UI.initialise(); // set up GUI window
        UI.addButton("Quit", UI::quit); // predefine method to quit GUI
        this.doDrawItalyFlag();
    }
    
    /**
     * Draw the Italy flag (green, white, red - vertical)
     */ 
    public void doDrawItalyFlag() {
        // GREEN STRIPE
        //draw first stripe
        Color fernGreen = new Color(0, 140, 69);
        UI.setColor(fernGreen);
        UI.fillRect(LEFT, TOP, WIDTH, HEIGHT);
        
        // WHITE STRIPE
        // draw second stripe
        Color brightWhite = new Color(244, 249, 255);
        UI.setColor(brightWhite);
        UI.fillRect(LEFT + WIDTH, TOP, WIDTH, HEIGHT);
        
        // RED STRIPE
        // draw third stripe
        Color flameScarlet = new Color(205, 33, 42);
        UI.setColor(flameScarlet);
        UI.fillRect(LEFT + 2 * WIDTH, TOP, WIDTH, HEIGHT);
    }
}