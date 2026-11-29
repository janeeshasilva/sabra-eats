package com.example.sabra_eats.repository;

import com.example.sabra_eats.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    // Shop ID එකෙන් විතරක් කෑම හොයන්න
    List<MenuItem> findByShopId(Long shopId);

    // Shop ID එක සහ Keyword එක දෙකෙන්ම කෑම හොයන්න (Search bar )
    @Query("SELECT m FROM MenuItem m WHERE m.shopId = :shopId AND LOWER(m.item_name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<MenuItem> findByShopIdAndKeyword(@Param("shopId") Long shopId, @Param("keyword") String keyword);
}