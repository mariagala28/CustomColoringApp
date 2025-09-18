/*
  CustomView class
  @author Maria Galatescu
 */
package edu.mariagalatescu.customcoloring;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.SurfaceView;

import java.util.ArrayList;

public class CustomView extends SurfaceView {
    private ArrayList<CustomElement> elements;
    private Paint paint;

    public CustomView(Context context, AttributeSet attrs) {
        super(context, attrs);
        paint = new Paint();
        elements = new ArrayList<>();

        // Six elements
        elements.add(new CustomElement("Sky", Color.CYAN, new RectF(0,0,800,600)));
        elements.add(new CustomElement("Ground", Color.GREEN, new RectF(0,600,800,1000)));
        elements.add(new CustomElement("House", Color.LTGRAY, new RectF(250,350,550,600)));
        elements.add(new CustomElement("Roof", Color.DKGRAY, new RectF(200,250,600,350)));
        elements.add(new CustomElement("Door", Color.rgb(139,69,19), new RectF(370,450,430,600)));
        elements.add(new CustomElement("Sun", Color.YELLOW, new RectF(600,100,700,200)));
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(Color.WHITE); // background
        for (CustomElement element : elements) {
            element.draw(canvas, paint);
        }
    }

    public ArrayList<CustomElement> getElements() {
        return elements;
    }
}
