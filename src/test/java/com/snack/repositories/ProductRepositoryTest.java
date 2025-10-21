package com.snack.repositories;

import com.snack.entities.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class ProductRepositoryTest {
    private ProductRepository productRepository;
    private Product product1;

    @BeforeEach
    public void setUp() {
        productRepository = new ProductRepository();
        product1 = new Product(1, "hamburguer-completo", 12, "D:\\Downloads\\hamburguer.jpg");
    }

    @Test
    public void deveVerificarSeOProdutoEAdicionadoCorretamente() {

        productRepository.append(product1);

        Product productId1 = productRepository.getById(1);

        assertEquals(productId1.getId(), product1.getId());
        assertEquals(productId1.getDescription(), product1.getDescription());
        assertEquals(productId1.getPrice(), product1.getPrice());

    }

    @Test
    public void deveVerificarSeOProdutoERemovidoDoArray(){
        productRepository.append(product1);

        productRepository.remove(1);

        assertThrows(NoSuchElementException.class,() ->{
            productRepository.getById(1);
        });

    }

    @Test
    public void deveVerificarAtualizarUmProdutoExistente(){
        productRepository.append(product1);
        Product productNovo = new Product(1, "6-paes-de-queijo", 7, null);

        productRepository.update(1, productNovo);
        Product productAtualizado = productRepository.getById(1);

        assertEquals(productAtualizado.getId(),productNovo.getId());
        assertEquals(productAtualizado.getDescription(),productNovo.getDescription());
        assertEquals(productAtualizado.getPrice(),productNovo.getPrice());
        assertEquals(productAtualizado.getImage(),productNovo.getImage());
    }

    @Test
    public void deveVerificarSeOProdutoERecuperadoCorretamente(){
        productRepository.append(product1);

        Product produtoComparacao = productRepository.getById(1);

        assertEquals(product1.getId(),produtoComparacao.getId());
        assertEquals(product1.getDescription(),produtoComparacao.getDescription());
        assertEquals(product1.getPrice(),produtoComparacao.getPrice());
        assertEquals(product1.getImage(),produtoComparacao.getImage());
    }

    @Test
    public void deveVerificarComportamentoCasoExcluaUmProdutoQueNaoExiste(){
        productRepository.append(product1);

        assertDoesNotThrow(() ->{
            productRepository.remove(2);
        });
    }

    @Test
    public void deveVerificarComportamentoCasoAtualizeUmProdutoQueENaoExiste(){
        Product productTeste =  new Product(1, "pao-e-ovo", 4, null);


        assertThrows(NoSuchElementException.class,() ->{
            productRepository.update(2, productTeste);
        });
    }

    @Test
    public void deveVerificarSeAceitaProdutosComIdsDuplicados(){
        productRepository.append(product1);

        Product productTeste =  new Product(1, "misto", 3, "D:\\Downloads\\hamburguer.jpg");

        productRepository.append(productTeste);

        assertEquals(product1.getId(), product1.getId());
        assertEquals(product1.getDescription(), product1.getDescription());
        assertEquals(product1.getPrice(), product1.getPrice());

    }

    @Test
    public void deveVerificarSeAListIniciaVazia(){

        List<Product> listaProduto =  productRepository.getAll();

        assertTrue(listaProduto.isEmpty());
    }
}
