package com.kcafe.kcafe_ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kcafe.kcafe_ecommerce.model.Produto;

// É A INTERFACE QUE EXTENDE(HERDA) O REPOSITORIO JPA DO SPRINGBOOT, QUE CONSEGUE FAZER COM QUE O CRUD SEJA POSSIVEL NA ENTIDADE ESPECIFICADA PELO LONG(ID).


public interface ProdutoRepository extends JpaRepository <Produto, Long> {
    

}
