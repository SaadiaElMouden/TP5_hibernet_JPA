package com.example.service;

import com.example.model.Salle;
import com.example.repository.SalleRepository;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class SalleServiceImpl implements SalleService {

    private final EntityManager entityManager;
    private final SalleRepository salleRepository;

    public SalleServiceImpl(EntityManager entityManager, SalleRepository salleRepository) {
        this.entityManager = entityManager;
        this.salleRepository = salleRepository;
    }

    @Override
    public List<Salle> findAvailableRooms(LocalDateTime start, LocalDateTime end) {
        // Ici: logique simple => délégation au repository
        return salleRepository.findAvailableRooms(start, end);
    }

    @Override
    public List<Salle> searchRooms(Map<String, Object> criteria) {
        return salleRepository.findByCriteria(criteria);
    }

    @Override
    public List<Salle> getPaginatedRooms(int page, int size) {
        // Sécurisation minimale: éviter les pages invalides
        if (page < 1) page = 1;
        if (size < 1) size = 1;

        return salleRepository.findAllPaginated(page, size);
    }

    @Override
    public int getTotalPages(int size) {
        if (size < 1) size = 1;

        long count = salleRepository.count();
        return (int) Math.ceil((double) count / size);
    }

    @Override
    public Salle getRoomById(Long id) {
        return salleRepository.findById(id);
    }

    @Override
    public List<Salle> getAllRooms() {
        return salleRepository.findAll();
    }

    @Override
    public void saveRoom(Salle salle) {
        EntityTransaction tx = entityManager.getTransaction();
        try {
            tx.begin();
            salleRepository.save(salle);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public void updateRoom(Salle salle) {
        EntityTransaction tx = entityManager.getTransaction();
        try {
            tx.begin();
            salleRepository.update(salle);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }

    @Override
    public void deleteRoom(Salle salle) {
        EntityTransaction tx = entityManager.getTransaction();
        try {
            tx.begin();
            salleRepository.delete(salle);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }
    }
}