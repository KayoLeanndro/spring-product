package com.kl.spring_product.repository;

import com.kl.spring_product.exception.ResouceNotFindException;
import com.kl.spring_product.models.Produto;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ProdutoRepository {

    private List<Produto> produtos = new ArrayList<Produto>();
    private Integer ultimoId = 0;

    /**
     * Retorna uma lista de produtos
     * @return List<Produto>
     * */
    public List<Produto> obterProdutos(){
        return this.produtos;
    }

    /**
     * Retorna um produto encontrado pelo id
     * @param id do produto que sera localizado
     * @return Retorna o produto caso seja encontrado
     * */
    public Optional<Produto> obterPorId(Integer id) {
        return produtos.stream().filter(produto -> Objects.equals(produto.getId(), id)).findFirst();
    }

    /**
     * Metodo para adicionar produto na lista.
     * @param produto que será adicionado
     * @return Retorna o produto adicionado
     * */
    public Produto adicionar(Produto produto){
        ++this.ultimoId;
        produto.setId(this.ultimoId);
        produtos.add(produto);
        return produto;
    }

    /**
     * Metodo para adicionar produto na lista.
     * @param id do produto que sera deletado
     * @return void
     * */
    public void deletar(Integer produtoId){

        Produto produtoExistente = obterPorId(produtoId)
                .orElseThrow(() ->
                        new ResouceNotFindException("Produto não encontrado"));

       this.produtos.removeIf(produto -> Objects.equals(produto.getId(), produtoExistente.getId()));
    }

    public Produto atualizar(Produto produto, Integer id) {

        Produto produtoExistente = obterPorId(id)
                .orElseThrow(() ->
                        new ResouceNotFindException("Produto não encontrado"));

        atualizarDadosProdutoHelper(produtoExistente, produto);

        return produtoExistente;
    }

    private void atualizarDadosProdutoHelper(
            Produto produtoExistente,
            Produto novoProduto) {

        produtoExistente.setNome(novoProduto.getNome());
        produtoExistente.setQuantidade(novoProduto.getQuantidade());
        produtoExistente.setValor(novoProduto.getValor());
        produtoExistente.setObservacao(novoProduto.getObservacao());
    }
}

