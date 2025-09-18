/*
  CustomView class
  @author Maria Galatescu
 */
package edu.mariagalatescu.customcoloring;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

public class CustomElement {
    private String name;
    private int color;
    private RectF bounds; // Rectangle bounds for simplicity

    public CustomElement(String name, int color, RectF bounds) {
        this.name = name;
        this.color = color;
        this.bounds = bounds;
    }

    public String getName() { return name; }
    public int getColor() { return color; }
    public void setColor(int color) { this.color = color; }

    public boolean isInBounds(float x, float y) {
        return bounds.contains(x, y);
    }

    public void draw(Canvas canvas, Paint paint) {
        paint.setColor(color);
        canvas.drawRect(bounds, paint);
    }
}
