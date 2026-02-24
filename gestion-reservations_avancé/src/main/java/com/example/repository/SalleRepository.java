package com.example.repository;

import com.example.model.Salle;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface SalleRepository {

    // 1) Salles disponibles sur un créneau donné
    List<Salle> findAvailableRooms(LocalDateTime start, LocalDateTime end);

    // 2) Recherche multi-critères (nom, capacité, bâtiment, étage, équipement...)
    List<Salle> findByCriteria(Map<String, Object> criteria);

    // 3) Pagination
    List<Salle> findAllPaginated(int page, int size);

    // Total des salles (utile pour calculer nbPages)
    long count();

    // CRUD
    Salle findById(Long id);
    List<Salle> findAll();
    void save(Salle salle);
    void update(Salle salle);
    void delete(Salle salle);
}