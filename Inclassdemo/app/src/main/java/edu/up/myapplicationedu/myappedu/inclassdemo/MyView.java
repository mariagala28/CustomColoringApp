package edu.up.myapplicationedu.myappedu.inclassdemo;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.graphics.Paint;
import android.view.View;

import androidx.annotation.NonNull;

import java.util.ArrayList;
//import android.util.Attributeset;

public class MyView extends SurfaceView implements View.OnTouchListener {
    private ArrayList<Spot> spots; // PART OF THE MODEL

    public MyView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setWillNotDraw(false);
        spots = new ArrayList<>();
        Spot s = new Spot(140, 500);
        spots.add(s);

    }

    @Override
    public void onDrawForeground(@NonNull Canvas canvas) {
        super.onDrawForeground(canvas);
        Paint pink = new Paint();
        pink.setARGB(255, 255, 128, 120);
        canvas.drawCircle(50, 50, 50, pink);
        for (Spot s : spots) {
            s.draw(canvas);
        }
    }

    @Override
    public boolean onTouch(View view, MotionEvent motionEvent) {
        //GOALS
        // 1 Know if this is a new tap (ACTION_DOWN?)
        if (motionEvent.getAction() == MotionEvent.ACTION_DOWN) {
            //2 Find the coordinate of the tap
            float x = motionEvent.getX();
            float y = motionEvent.getY();

            //3 Create a spot
            Spot newSpot = new Spot(x, y);

            //4 Add my new spot to the list of spots
            spots.add(newSpot);

            this.setOnTouchListener(this);


            // 5 DO I NEED TO LET SOMEONE KNOW I MADE A NEW SPOT?
            invalidate();


        }
        return false;
    }

}


