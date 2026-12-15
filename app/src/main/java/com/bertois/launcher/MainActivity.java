package com.bertois.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText usernameInput = findViewById(R.id.username_input);
        Spinner versionSpinner = findViewById(R.id.version_spinner);
        Button playButton = findViewById(R.id.play_button);
        Button modsButton = findViewById(R.id.mods_button);
        Button skinsButton = findViewById(R.id.skins_button);

        String[] versions = {"1.21.4 (Vanilla)", "1.20.4 (Fabric)", "1.16.5 (Forge)", "1.12.2 (Forge)", "1.8.9 (PvP)"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, versions);
        versionSpinner.setAdapter(adapter);

        playButton.setOnClickListener(v -> {
            String player = usernameInput.getText().toString().trim();
            String selectedVersion = versionSpinner.getSelectedItem().toString();
            if (player.isEmpty()) {
                Toast.makeText(this, "يرجى كتابة اسم الحساب الأوفلاين أولاً!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "جاري تشغيل BertoisLauncher (" + selectedVersion + ") باسم: " + player, Toast.LENGTH_LONG).show();
            }
        });

        modsButton.setOnClickListener(v -> 
            Toast.makeText(this, "جاري فتح قائمة تحميل المودات...", Toast.LENGTH_SHORT).show()
        );

        skinsButton.setOnClickListener(v -> 
            Toast.makeText(this, "اختر ملف السكن (PNG) لتطبيقه", Toast.LENGTH_SHORT).show()
        );
    }
          }
