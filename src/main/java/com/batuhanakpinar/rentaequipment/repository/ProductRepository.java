package com.batuhanakpinar.rentaequipment.repository;

import com.batuhanakpinar.rentaequipment.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {

    // Burası şimdilik boş kalabilir, JpaRepository bize tüm temel metodları verir.

}
