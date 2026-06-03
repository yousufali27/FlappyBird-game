

import java.awt.Image;


public  class Bird {
   // Bird
    public int birdX = Constants.baseWidth / 8;
    public int birdY = Constants.baseHeight / 2;
    public int birdWidth = 34;
    public int birdHeight = 24;
        int x = birdX;
        int y = birdY;
        int width = birdWidth;
        int height = birdHeight;
        Image img;

        public Bird(Image img) {
            this.img = img;
        }
    }
