package com.example.l4;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import org.jspecify.annotations.NonNull;

public class MainActivity extends AppCompatActivity {
    TextView textView;
    ConstraintLayout Layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        textView=findViewById(R.id.textview);
        Layout=findViewById(R.id.constraintLayout);
        registerForContextMenu(textView);
    }
    @Override
    public void onCreateContextMenu(ContextMenu menu, View V,ContextMenu.ContextMenuInfo menuInfo){
        menu.setHeaderTitle("CHOOS THE COLOR");
        menu.add("Yellow");
        menu.add("Red");
        menu.add("Blue");
        super.onCreateContextMenu(menu,V,menuInfo);
    }
    public boolean onContextItemSelected(@NonNull MenuItem item){
        if(item.getTitle().equals("Yellow")){
            Layout.setBackgroundColor(Color.YELLOW);
        }
        if(item.getTitle().equals("Red")){
            Layout.setBackgroundColor(Color.RED);
        }
        if(item.getTitle().equals("Blue")){
            Layout.setBackgroundColor(Color.BLUE);
        }
        return true;
    }
}