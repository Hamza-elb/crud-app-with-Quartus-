package me.elbourissi;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;


@Entity
public class Produit extends PanacheEntity {
    public String nom;
    public double prix;
    public int stock;
}
