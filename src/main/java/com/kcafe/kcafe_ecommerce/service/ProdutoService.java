package com.kcafe.kcafe_ecommerce.service;

import com.kcafe.kcafe_ecommerce.model.Produto;
import com.kcafe.kcafe_ecommerce.repository.ProdutoRepository;

import java.util.List;

import org.springframework.stereotype.Service;

// É AQUI QUE FAZ TUDO QUANTO É OPERAÇÃO QUE NÃO TENHA HAVER COM O BANCO, EXEMPLO: CALCULOS NO CARRINHO E ETC




@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    //Listar
    public List<Produto> getAll() {
        return produtoRepository.findAll();
    }
    //Criar
    public Produto save (Produto produto) {
        return produtoRepository.save(produto);
    }
    //Excluir
    public void deleteById(Long id) {
        produtoRepository.deleteById(id);
    }
    
    

}
