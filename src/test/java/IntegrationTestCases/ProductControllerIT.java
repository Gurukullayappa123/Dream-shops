package IntegrationTestCases;

import com.DailyCodWork.Dream_shops.Auth.JwtUtil;
import com.DailyCodWork.Dream_shops.DreamShopsApplication;
import com.DailyCodWork.Dream_shops.dto.ProductDto;
import com.DailyCodWork.Dream_shops.repository.ProductRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = DreamShopsApplication.class)
@Transactional
@AutoConfigureMockMvc(addFilters = false)
@Sql(scripts = "/test-Product.sql")
public class ProductControllerIT {

	private static final String url = "/v1/products";

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private JwtUtil jwtUtil;

	@Test
	void test_CreateProduct_Success() throws Exception {

		ProductDto product = ProductDto.builder()
			.name("Laptop")
			.description("jhbhj")
			.brand("Dell")
			.price(1000.0)
			.inventory(1)
			.build();

		mockMvc
			.perform(
					post(url).contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(product)))
			.andExpect(status().isCreated())
			.andExpect(jsonPath("$.success").value(true))
			.andExpect(jsonPath("$.response.name").value("Laptop"))
			.andExpect(jsonPath("$.response.brand").value("Dell"));
	}

	@Test
	void test_getAllProducts_success() throws Exception {
		mockMvc.perform(get(url + "/all"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.success").value(true))
			.andExpect(jsonPath("$.response").isArray())
			.andExpect(jsonPath("$.response[0].name").value("GG Product"));
	}

	@Test
	void get_productByID_Success() throws Exception {
		Long id = 23L;
		mockMvc.perform(get(url + "/" + id).contentType(MediaType.APPLICATION_JSON))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.success").value(true))
			.andExpect(jsonPath("$.response.id").value(id))
			.andExpect(jsonPath("$.response.name").value("Test Product"));
	}

	@Test
	void Test_Update_product_Success() throws Exception {
		long id = 23L;
		ProductDto update = ProductDto.builder().Id(id).brand("hhh").name("hh").build();

		mockMvc
			.perform(put(url + "/update").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(update)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.success").value(true))
			.andExpect(jsonPath("$.response.id").value(id))
			.andExpect(jsonPath("$.response.name").value("hh"));
	}

	@Test
	void Test_Delete_Product_Success() throws Exception {
		long productId = 23L;

		mockMvc.perform(delete(url + "/delete/" + productId).contentType(MediaType.APPLICATION_JSON))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.success").value(true))
			.andExpect(jsonPath("$.response").value("product Deleted Successfully"));

	}

	@Test
	void Test_Product_GetBYName_Success() throws Exception {
		String name = "test2";

		mockMvc.perform(get(url + "/ByName").param("productName", name).contentType(MediaType.APPLICATION_JSON))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.success").value(true));
	}

	@Test
	void Test_GetProductBYName_and_Category_Success() throws Exception {
		Long categoryId = 4L;
		String brand = "gg";

		mockMvc
			.perform(get(url + "/filter").param("categoryId", String.valueOf(categoryId))
				.param("brandName", brand)
				.contentType(MediaType.APPLICATION_JSON))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.success").value(true));

	}

}
