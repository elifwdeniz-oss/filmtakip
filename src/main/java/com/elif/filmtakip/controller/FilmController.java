package com.elif.filmtakip.controller;

import com.elif.filmtakip.model.Film;
import com.elif.filmtakip.service.FilmService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/filmler")
public class FilmController {

    private final FilmService service;

    public FilmController(FilmService service) {
        this.service = service;
    }


    @GetMapping
    public List<Film> listele() {
        return service.tumunuGetir();
    }


    @GetMapping("/izlenenler")
    public List<Film> izlenenler() {
        return service.durumaGore(true);
    }


    @GetMapping("/izlenecekler")
    public List<Film> izlenecekler() {
        return service.durumaGore(false);
    }


    @PostMapping
    public Film ekle(@RequestBody Film film) {
        return service.kaydet(film);
    }

    // PUT /api/filmler/1/izlendi -> izlendi durumunu degistir
    @PutMapping("/{id}/izlendi")
    public Film izlendi(@PathVariable Long id) {
        return service.izlendiDegistir(id);
    }

    @DeleteMapping("/{id}")
    public void sil(@PathVariable Long id) {
        service.sil(id);
    }
}