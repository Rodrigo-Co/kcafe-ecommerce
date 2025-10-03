package com.kcafe.kcafe_ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kcafe.kcafe_ecommerce.model.Produto;

public interface ProdutoRepository extends JpaRepository <Produto, Long> {
    

}
