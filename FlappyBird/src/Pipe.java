

import java.awt.Image;


    public class Pipe {

// Pipe

protected int x= Constants.baseWidth;
protected int y = 0;
protected int width = 80;
protected int height = 400;
    
        Image img;
        boolean passed = false;

    public  Pipe(Image img) {
            this.img = img;
        }
    }
