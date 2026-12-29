package com.example.l5;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.net.URI;

public class MainActivity extends AppCompatActivity {
    EditText pno,msg;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        pno=findViewById(R.id.pno);
        msg=findViewById(R.id.SMS);
        btn=findViewById(R.id.button);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String PNO=pno.getText().toString().trim();
                if(PNO.matches("\\d{10}")){
                    Intent intent=new Intent(Intent.ACTION_VIEW, Uri.fromParts("SMS",PNO,null));
                    intent.putExtra("SPAS_body",msg.getText().toString().trim());
                    startActivity(intent);
                }else{
                    pno.setError("Enter the valid 10 digit number");
                    pno.requestFocus();
                }
            }
        });
    }
}