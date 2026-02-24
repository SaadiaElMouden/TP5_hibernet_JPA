package com.example.service;

import com.example.model.Salle;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface SalleService {

    // Trouver les salles libres dans un créneau (start -> end)
    List<Salle> findAvailableRooms(LocalDateTime start, LocalDateTime end);

    // Recherche multi-critères (nom, capacité, bâtiment, étage, équipement...)
    List<Salle> searchRooms(Map<String, Object> criteria);

    // Pagination des salles (page 1..N)
    List<Salle> getPaginatedRooms(int page, int size);

    // Nombre total de pages (utile pour affichage)
    int getTotalPages(int size);

    // CRUD côté service
    Salle getRoomById(Long id);
    List<Salle> getAllRooms();
    void saveRoom(Salle salle);
    void updateRoom(Salle salle);
    void deleteRoom(Salle salle);
}