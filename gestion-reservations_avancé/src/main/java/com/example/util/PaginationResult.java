package com.example.util;

import java.util.List;

/**
 * Classe générique représentant un résultat paginé.
 * Permet de regrouper les éléments + infos de pagination.
 */
public class PaginationResult<T> {

    private List<T> items;
    private int currentPage;
    private int pageSize;
    private int totalPages;
    private long totalItems;

    public PaginationResult(List<T> items, int currentPage, int pageSize, long totalItems) {
        this.items = items;
        this.currentPage = currentPage;
        this.pageSize = pageSize;
        this.totalItems = totalItems;

        // Calcul du nombre total de pages
        this.totalPages = (int) Math.ceil((double) totalItems / pageSize);
    }

    public List<T> getItems() {
        return items;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public int getPageSize() {
        return pageSize;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public long getTotalItems() {
        return totalItems;
    }

    /**
     * Indique s'il existe une page suivante
     */
    public boolean hasNext() {
        return currentPage < totalPages;
    }

    /**
     * Indique s'il existe une page précédente
     */
    public boolean hasPrevious() {
        return currentPage > 1;
    }
}