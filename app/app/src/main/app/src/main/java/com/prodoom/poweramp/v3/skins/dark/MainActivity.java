package com.prodoom.poweramp.v3.skins.dark;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final String POWERAMP_PACKAGE = "com.maxmpz.audioplayer";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        int pad = (int) (24 * getResources().getDisplayMetrics().density);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.parseColor("#0B0B0D"));
        root.setFitsSystemWindows(true);
        root.setPadding(pad, pad, pad, pad);

        TextView title = new TextView(this);
        title.setText(R.string.skin_name);
        title.setTextColor(Color.WHITE);
        title.setTextSize(28f);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText(R.string.skin_description);
        subtitle.setTextColor(Color.parseColor("#C8C8D2"));
        subtitle.setTextSize(15f);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, pad / 2, 0, pad / 2);

        TextView instructions = new TextView(this);
        instructions.setText(R.string.info_text);
        instructions.setTextColor(Color.parseColor("#9A9AA4"));
        instructions.setTextSize(14f);
        instructions.setGravity(Gravity.CENTER);
        instructions.setPadding(0, 0, 0, pad);

        Button openButton = new Button(this);
        openButton.setText(R.string.open_poweramp);
        openButton.setBackgroundResource(R.drawable.prodoom_button_bg);
        openButton.setTextColor(Color.WHITE);
        openButton.setPadding(pad, pad / 2, pad, pad / 2);
        openButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent launchIntent = getPackageManager().getLaunchIntentForPackage(POWERAMP_PACKAGE);
                if (launchIntent != null) {
                    startActivity(launchIntent);
                } else {
                    Toast.makeText(MainActivity.this, R.string.poweramp_missing, Toast.LENGTH_LONG).show();
                }
            }
        });

        root.addView(title);
        root.addView(subtitle);
        root.addView(instructions);
        root.addView(openButton);

        setContentView(root);
    }
}
