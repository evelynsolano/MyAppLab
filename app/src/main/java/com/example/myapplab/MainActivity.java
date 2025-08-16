package com.example.myapplab;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Mascota> mascotas;
    private RecyclerView recyclerViewMascotas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewMascotas = findViewById(R.id.recyclerViewMascotas);
        recyclerViewMascotas.setLayoutManager(new LinearLayoutManager(this));

        inicializarListaMascotas();

        MascotaAdapter adapter = new MascotaAdapter(mascotas);
        recyclerViewMascotas.setAdapter(adapter);
    }

    private void inicializarListaMascotas() {
        mascotas = new ArrayList<>();
        mascotas.add(new Mascota(R.drawable.abis, "Abis", 5));
        mascotas.add(new Mascota(R.drawable.arturito, "Arturito", 3));
        mascotas.add(new Mascota(R.drawable.bengalí, "Bengalí", 2));
        mascotas.add(new Mascota(R.drawable.bomby, "Bomby", 4));
        mascotas.add(new Mascota(R.drawable.curly, "Curly", 1));
        mascotas.add(new Mascota(R.drawable.georgina, "Georgina", 5));
        mascotas.add(new Mascota(R.drawable.maine, "Maine", 3));
        mascotas.add(new Mascota(R.drawable.nor, "Nor", 2));
        mascotas.add(new Mascota(R.drawable.ragdoll, "Ragdoll", 4));
        mascotas.add(new Mascota(R.drawable.sphyn, "Sphyn", 3));
        mascotas.add(new Mascota(R.drawable.azuli, "Azuli", 2));
        mascotas.add(new Mascota(R.drawable.chanti, "Chanti", 4));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu); // Asegúrate de tener este archivo creado
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_favoritos) {
            Intent intent = new Intent(this, FavoritosActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}

