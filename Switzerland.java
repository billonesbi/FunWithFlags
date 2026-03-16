import ecs100.*; // import the ecs100 library
import java.awt.Color; // note the capitalisation and spelling
/**
 * Drawing the Switzerland flag
 *
 * @author Bianca
 * @version 17/03/26
 */

public class Switzerland
{
    // Fields
    private final double X = 100.0; // horizontal centre of flag
    private final double Y = 90.0; // vertical centre of flag
    private final double SPACE = 200.0; // spaces between stripes
    
    /**
     * Constructor for Flags GUI
     */
    public Switzerland() {
        // boiler plate code
        UI.initialise(); // set up GUI window
        UI.addButton("Quit", UI::quit); // predefine method to quit GUI
        this.doDrawSwitzerlandFlag();
    }
    
    /**
     * Draw the Switzerland flag (red square, white cross)
     */
    public void doDrawSwitzerlandFlag() {
        // RED RECTANGLE
        //draw initial rectangle
        Color red = new Color(218, 41, 28);
        UI.setColor(red);
        UI.fillRect(X, Y, X+SPACE, Y+SPACE);
        
        // WHITE CROSS
        // draw horizontal white line
        Color white = new Color(255, 255, 255);
        UI.setColor(white);
        UI.fillRect(X+50, Y+110, X+100, Y-20);
        
        // draw vertical white line
        UI.setColor(white);
        UI.fillRect(X+110, Y+50, X-25, Y+100);
        
    }
    

}