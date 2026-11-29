package com.elif.filmtakip.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String baslik;
    private String yonetmen;
    private Integer yil;
    private String tur;
    private Integer puan;
    private boolean izlendi;

    public Film() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBaslik() { return baslik; }
    public void setBaslik(String baslik) { this.baslik = baslik; }

    public String getYonetmen() { return yonetmen; }
    public void setYonetmen(String yonetmen) { this.yonetmen = yonetmen; }

    public Integer getYil() { return yil; }
    public void setYil(Integer yil) { this.yil = yil; }

    public String getTur() { return tur; }
    public void setTur(String tur) { this.tur = tur; }

    public Integer getPuan() { return puan; }
    public void setPuan(Integer puan) { this.puan = puan; }

    public boolean isIzlendi() { return izlendi; }
    public void setIzlendi(boolean izlendi) { this.izlendi = izlendi; }
}