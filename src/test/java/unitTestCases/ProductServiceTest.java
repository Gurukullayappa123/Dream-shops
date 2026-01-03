package unitTestCases;

import com.DailyCodWork.Dream_shops.dto.ProductDto;
import com.DailyCodWork.Dream_shops.model.Product;
import com.DailyCodWork.Dream_shops.repository.ProductRepository;
import com.DailyCodWork.Dream_shops.serviceImpl.ImplProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

	@Mock
	private ProductRepository productRepository;

	@InjectMocks
	private ImplProductService productService;

	private Product product;

	private ProductDto productDto;

	@BeforeEach
	void setUp() {
		product = new Product();

		product.setId(12L);
		product.setName("test1");
		product.setBrand("BrandX");
		product.setDescription("A test product");
		product.setPrice(99.99);
		product.setInventory(10);

		productDto = Product.fromEntity(product);

	}

	@Test
	void addProduct_Success() {

		when(productRepository.existsById(12L)).thenReturn(false);
		when(productRepository.save(any(Product.class))).thenReturn(product);

		ProductDto saved = productService.AddProduct(productDto);
		assertNotNull(saved);
		assertEquals("test1", saved.getName());
		verify(productRepository, Mockito.times(1)).save(any(Product.class));

	}

}