package com.example.l1;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    CheckBox pizza,burger,noodles,fries;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        pizza=findViewById(R.id.pizza);
        burger=findViewById(R.id.burger);
        noodles=findViewById(R.id.noodles);
        fries=findViewById(R.id.fries);
    }
    public void btnClick(View view){
        int total=0;
        StringBuilder result=new StringBuilder();
        if(pizza.isChecked()){
            total+=100;
            result.append(" ").append(pizza.getText());
        }
        if(burger.isChecked()){
            total+=200;
            result.append(" ").append(burger.getText());
        }
        if(noodles.isChecked()){
            total+=300;
            result.append(" ").append(noodles.getText());
        }
        if(fries.isChecked()){
            total+=400;
            result.append(" ").append(fries.getText());
        }
        if(total>0){
            Toast.makeText(MainActivity.this,"Toast Coast of items:"+total+"\n Selected itmes are:"+result.toString(),Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(MainActivity.this,"None are Selected",Toast.LENGTH_SHORT).show();
        }
    }
}