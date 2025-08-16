package com.example.myapplab;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class FavoritosActivity extends AppCompatActivity {

    private ArrayList<Mascota> mascotasFavoritas;
    private RecyclerView recyclerViewFavoritos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favoritos);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Botón atrás

        recyclerViewFavoritos = findViewById(R.id.recyclerViewFavoritos);
        recyclerViewFavoritos.setLayoutManager(new LinearLayoutManager(this));

        inicializarMascotasFavoritas();

        MascotaAdapter adapter = new MascotaAdapter(mascotasFavoritas);
        recyclerViewFavoritos.setAdapter(adapter);
    }

    private void inicializarMascotasFavoritas() {
        mascotasFavoritas = new ArrayList<>();
        mascotasFavoritas.add(new Mascota(R.drawable.abis, "Abis", 3));
        mascotasFavoritas.add(new Mascota(R.drawable.arturito, "Arturito", 5));
        mascotasFavoritas.add(new Mascota(R.drawable.bengalí, "Bengalí", 4));
        mascotasFavoritas.add(new Mascota(R.drawable.bomby, "Bomby", 4));
        mascotasFavoritas.add(new Mascota(R.drawable.curly, "Curly", 1));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Cierra esta activity
        return true;
    }
}
