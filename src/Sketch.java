import processing.core.PApplet;

public class Sketch extends PApplet {

   // Variables to set the window size
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;

    // The settings() method is called once when the program starts. It is used to set the size of the window and other settings.
    @Override
    public void settings() {
        size(WINDOW_WIDTH, WINDOW_HEIGHT);
        // fullScreen(2); // 2 = full screen on second monitor
    }
    
    // The setup() method is called once when the program starts. It is used to initialize variables, load images, etc.
    @Override
    public void setup() {
        background(128); // Set the background color to a greyish color
    }

    // The draw() method is called repeatedly to create the animation. It is used to draw shapes, images, and text on the screen.
    @Override
    public void draw() {

    }

    // Custom Functions
    
}