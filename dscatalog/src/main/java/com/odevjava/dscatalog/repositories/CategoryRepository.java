package com.odevjava.dscatalog.repositories;

import com.odevjava.dscatalog.entities.Category;
import com.odevjava.dscatalog.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

}
