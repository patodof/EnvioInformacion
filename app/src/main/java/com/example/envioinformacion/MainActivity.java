package com.example.envioinformacion;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        Button boton_enviar = findViewById(R.id.boton_enviar);

        boton_enviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText input_nombre = findViewById(R.id.input_nombre);
                EditText input_edad = findViewById(R.id.input_edad);

                String valor_nombre = input_nombre.getText().toString();
                String valor_edad = input_edad.getText().toString();

                //Enviar informacion a Activity
                Intent nueva_activity = new Intent(MainActivity.this , ResultadoActivity.class);
                nueva_activity.putExtra("NOMBRE", valor_nombre);
                nueva_activity.putExtra("EDAD", valor_edad);

                //iniciar activity
                startActivity(nueva_activity);


            }
        });
    }
}