package edu.up.myapplicationedu.myappedu.inclassdemo;

import android.graphics.Canvas;
import android.graphics.Paint;

import java.util.Random;

public class Spot {

    enum Shape {
        CIRCLE, OVAL
    }
    private float cx, cy, r;
    private Paint color;
    private Shape type;

    // Constructor
    public Spot(float x, float y) {
        cx = x;
        cy = y;
        r = 25;
        color = new Paint();
        Random rand = new Random();
        int red = rand.nextInt(256);
        int green = rand.nextInt(256);
        int blue = rand.nextInt(256);
        color.setARGB(255, red, green, blue);
        type = Shape.CIRCLE;
    }

    // Setters

    // Draw method
    public void draw(Canvas canvas) {
        switch (type)
        {
            case CIRCLE:
                canvas.drawCircle(cx, cy, r, color);
            case OVAL:
                canvas.drawOval(cx-r,cy-r,cx+2*r,cy+r, color);break;

        }

    }
}