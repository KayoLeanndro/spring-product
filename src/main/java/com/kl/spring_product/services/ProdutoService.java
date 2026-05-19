package com.kl.spring_product.services;

import com.kl.spring_product.models.Produto;
import com.kl.spring_product.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    /**
     * Retorna uma lista de produtos
     * @return List<Produto>
     * */
    public List<Produto> obterProdutos () {
        return produtoRepository.obterProdutos();
    }

    /**
     * Retorna um produto encontrado pelo id
     * @param id do produto que sera localizado
     * @return Retorna o produto caso seja encontrado
     * */
    public Optional<Produto> obterPorId(Integer id) {
      return produtoRepository.obterPorId(id);
    }

    /**
     * Metodo para adicionar produto na lista.
     * @param produto que será adicionado
     * @return Retorna o produto adicionado
     * */
    public Produto adicionar(Produto produto){
       return produtoRepository.adicionar(produto);
    }

    /**
     * Metodo para adicionar produto na lista.
     * @param produtoId do produto que sera deletado
     * @return void
     * */
    public void deletar(Integer produtoId){
        produtoRepository.deletar(produtoId);
    }

    public Produto atualizar(Produto produto, Integer id) {
        return produtoRepository.atualizar(produto, id);
    }
}
