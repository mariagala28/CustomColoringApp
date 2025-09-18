package edu.up.myapplicationedu.myappedu.inclassdemo;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnTouchListener{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
   //     TextView leftTextView = findViewById(R.id.leftTextView);
   //     leftTextView.setText("New EXCITING TEXT");

   //     TextView textWorld = findViewById(R.id.textWorld);
     //   textWorld.setText("Happy Birthday Dog");

     //   Button topButton = findViewById(R.id.topButton);

    //    topButton.setOnClickListener(new View.OnClickListener(){
        //    @Override
         //   public void onClick(View view){
           //     leftTextView.setText("You clicked me!");
           // }
      //  });

    }

    @Override
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return false;
    }
}
