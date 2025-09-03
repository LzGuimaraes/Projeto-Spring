package com.example.meu_primeiro_springboot.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.meu_primeiro_springboot.exceptions.RecursoNaoEncontradoException;
import com.example.meu_primeiro_springboot.model.Produto;
import com.example.meu_primeiro_springboot.repository.ProdutoRepository;

@Service
public class ProdutoService {
  
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }
    
    public List<Produto> listarProduto(){
        return produtoRepository.findAll();
    }

    public Produto buscarPorID(Long id){
        return produtoRepository.findById(id)
                .orElseThrow(()-> new RecursoNaoEncontradoException("Produto com ID " + id + " não encontrado "));
    }

    public Produto salvaProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    public void deletarProduto(Long id){
        if(!produtoRepository.existsById(id)){
            throw new RecursoNaoEncontradoException("Produto com ID" + id +" Não encontrado");
        }
        produtoRepository.deleteById(id);
    }
}
