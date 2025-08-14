package com.example.myapplab;

public class Mascota {
    private int foto;
    private String nombre;
    private int rating;

    public Mascota(int foto, String nombre, int rating) {
        this.foto = foto;
        this.nombre = nombre;
        this.rating = rating;
    }

    public int getFoto() {
        return foto;
    }

    public String getNombre() {
        return nombre;
    }

    public int getRating() {
        return rating;
    }

    public void aumentarRating() {
        this.rating++;
    }
}

