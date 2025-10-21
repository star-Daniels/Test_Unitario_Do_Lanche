package com.snack.repositories;

import com.snack.entities.Product;
import com.snack.services.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;


import java.io.File;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {
    ProductService productService;
    Product product;

    @BeforeEach
    public void setUp() {
        productService = new ProductService();
        product = new Product(1, "hamburguer-completo", 12, "D:\\Downloads\\hamburguer.jpg");
    }

    @Test
    public void verificarSalvarProdutoComImagemVálida(){
        assertTrue(productService.save(product));
    }


    @Test
    public void verificarSalvarProdutoComImagemInvalida(){
        product = new Product(1, "hamburguer-completo", 12, "D:\\Downloads\\h.jpg");

        assertFalse(productService.save(product));
    }

    @Test
    public void verificarAtualizarImagemDoProduto(){
        productService.save(product);

        Product productAtualizado = new Product(1, "hamburguer-completo", 12, "D:\\Downloads\\hamburguer.jpg");
        productService.update(productAtualizado);

        File arquivo = new File(productService.getImagePathById(product.getId()));
        assertTrue(arquivo.exists());

    }

    @Test
    public void verificarRemoverImagemDoProduto(){
        productService.save(product);

        productService.remove(product.getId());

        assertThrows(NoSuchElementException.class,() -> {
            File arquivo = new File(
                    productService.getImagePathById(product.getId()));
        });

    }
}
