package com.snack.repositories;

import com.snack.applications.ProductApplication;
import com.snack.entities.Product;
import com.snack.services.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class ProductApplicationTest {
    ProductService productService;
    ProductRepository productRepository;
    ProductApplication productApplication;
    Product product1;
    Product product2;

    @BeforeEach
    public void setUp() {
        productService = new ProductService();
        productRepository = new ProductRepository();
        productApplication = new ProductApplication(productRepository, productService);

        product1 = new Product(1, "hamburguer-completo", 12, "D:\\Downloads\\hamburguer.jpg");
        product2 = new Product(2, "hamburguer-de-ovo", 6, "D:\\Downloads\\hamburguer.jpg");
    }

    @Test
    public void deveVerificarListagemDeTodosOsProdutos() {
        productApplication.append(product1);
        productApplication.append(product2);

        List<Product> produtos = productApplication.getAll();

        assertEquals(2, produtos.size());
        assertTrue(produtos.contains(product1));
        assertTrue(produtos.contains(product2));
    }

    @Test
    public void deveVerificarObtencaoDeProdutoValidoPorId(){
        productApplication.append(product1);
        productApplication.append(product2);

        Product productId1 = productApplication.getById(product1.getId());

        assertEquals(productId1.getId(), product1.getId());
        assertEquals(productId1.getDescription(), product1.getDescription());
        assertEquals(productId1.getPrice(), product1.getPrice());

        File arquivo = new File(productService.getImagePathById(1));
        assertTrue(arquivo.exists());

    }

    @Test
    public void deveVerificarObtencaoDeProdutoInvalidoPorId(){
        productApplication.append(product1);

        assertThrows(NoSuchElementException.class,() ->{
            productApplication.getById(2);
        });

    }

    @Test
    public void deveVerificarSeUmProdutoExistePorId(){
        productApplication.append(product1);

        assertTrue(productApplication.exists(product1.getId()));

    }

    @Test
    public void deveVerificarSeUmProdutoNaoExistePorId(){
        productApplication.append(product1);

        assertFalse(productApplication.exists(2));

    }

    @Test
    public void deveVerificarSalvarUmNovoProdutoComSucesso(){
        productApplication.append(product1);

        Product productId1 = productApplication.getById(product1.getId());

        assertEquals(product1.getId(), productId1.getId());
        assertEquals(product1.getDescription(), productId1.getDescription());
        assertEquals(product1.getPrice(), productId1.getPrice());
        assertNotNull(productId1.getImage());
    }

    @Test
    public void deveVerificarRemoverUmProdutoExistente(){
        productApplication.append(product1);

        productApplication.remove(product1.getId());

        assertThrows(NoSuchElementException.class,() ->{productApplication.getById(product1.getId());});
    }

    @Test
    public void deveVerificarRemoverUmProdutoInexistente(){
        productApplication.append(product1);

        productApplication.remove(4);

        assertThrows(NoSuchElementException.class, () -> productApplication.remove(1));

    }

    @Test
    public void deveVerificarAtualizarUmProdutoExistente(){
        productApplication.append(product1);

        Product productAtualizado = new Product(1, "hamburguer-full", 12, "D:\\Downloads\\hamburguer.jpg");
        productApplication.update(productAtualizado.getId(), productAtualizado);

        File arquivo = new File(productService.getImagePathById(1));
        assertTrue(arquivo.exists());

    }


}
