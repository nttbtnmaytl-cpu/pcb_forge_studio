package com.pcbforgestudio.app;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#111318"));
        root.setPadding(48, 64, 48, 48);

        TextView title = new TextView(this);
        title.setText("PCB Forge Studio");
        title.setTextColor(Color.WHITE);
        title.setTextSize(24f);

        TextView subtitle = new TextView(this);
        subtitle.setText("Trace & Etch Workspace • SDK 34 Ready");
        subtitle.setTextColor(Color.parseColor("#9AA4B2"));
        subtitle.setTextSize(14f);
        subtitle.setPadding(0, 16, 0, 32);

        TextView info = new TextView(this);
        info.setText("• Reference: 1 oz Cu (35 µm)\n• Example: 2A / 10°C ΔT -> ~0.7 mm trace\n• Next: Gerber/Canvas viewer & DRC checks");
        info.setTextColor(Color.parseColor("#E2E8F0"));
        info.setTextSize(16f);

        root.addView(title);
        root.addView(subtitle);
        root.addView(info);
        setContentView(root);
    }
}
