package com.elif.filmtakip.service;

import com.elif.filmtakip.model.Film;
import com.elif.filmtakip.repository.FilmRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmService {

    private final FilmRepository repository;

    public FilmService(FilmRepository repository) {
        this.repository = repository;
    }

    public List<Film> tumunuGetir() {
        return repository.findAll();
    }

    public List<Film> durumaGore(boolean izlendi) {
        return repository.findByIzlendi(izlendi);
    }

    public Film kaydet(Film film) {

        if (film.getPuan() != null) {
            if (film.getPuan() < 1) film.setPuan(1);
            if (film.getPuan() > 10) film.setPuan(10);
        }
        return repository.save(film);
    }

    public Film izlendiDegistir(Long id) {
        Film film = repository.findById(id).orElseThrow();
        film.setIzlendi(!film.isIzlendi());
        return repository.save(film);
    }

    public void sil(Long id) {
        repository.deleteById(id);
    }
}