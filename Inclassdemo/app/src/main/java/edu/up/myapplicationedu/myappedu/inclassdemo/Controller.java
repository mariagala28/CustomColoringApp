package edu.up.myapplicationedu.myappedu.inclassdemo;

import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

public class Controller implements SeekBar.OnSeekBarChangeListener, View.OnClickListener {

    private TextView leftTextView;
    private int countNum;

    public Controller(TextView ltv) {
        leftTextView = ltv;
        countNum = 0;
    }

    @Override
    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
        leftTextView.setText("" + i);
    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onClick(View v) {
        Button bottomButton = (Button) v;
        bottomButton.setText("you clicked me" + countNum++ + "times");
    }
}

