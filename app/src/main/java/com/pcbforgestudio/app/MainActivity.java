package com.pcbforgestudio.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("PCB Forge Studio Ready");
        tv.setPadding(48, 48, 48, 48);
        setContentView(tv);
    }
}
