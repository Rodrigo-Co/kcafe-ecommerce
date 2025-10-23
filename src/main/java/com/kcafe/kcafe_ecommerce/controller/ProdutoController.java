package com.kcafe.kcafe_ecommerce.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kcafe.kcafe_ecommerce.model.Produto;
import com.kcafe.kcafe_ecommerce.service.ProdutoService;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

// FAZ A LIGAÇÃO ENTRE O BANCO DE DADOS E O FRONTEND 



@RestController
@RequestMapping("/produtos")

public class ProdutoController {

        private final ProdutoService produtoService;
        public ProdutoController(ProdutoService produtoService) {
                this.produtoService = produtoService;
        }

        @GetMapping
        public List<Produto> getAll() {
                return produtoService.getAll();
        }
        
        @PostMapping
        public Produto create(@RequestBody Produto produto) {
                return produtoService.save(produto);
        }

        @DeleteMapping("/{id}")
        public void delete(@PathVariable Long id) {
                produtoService.deleteById(id);
        }
        
                
        
        
        

}
