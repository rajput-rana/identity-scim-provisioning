/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import com.rss.identity.administrator.AdministratorRepository;
import org.springframework.web.client.RestTemplate;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public class IdentityProvisioningIntegrationTests {

	@LocalServerPort
	int port;

	@Autowired
	private AdministratorRepository administrators;

	@Autowired
	private RestTemplateBuilder builder;

	@Test
	void testFindAll() {
		administrators.findAll();
		administrators.findAll(); // served from cache
	}

	@Test
	void testManagerDetails() {
		RestTemplate template = builder.rootUri("http://localhost:" + port).build();
		ResponseEntity<String> result = template.exchange(RequestEntity.get("/managers/1").build(), String.class);
		assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
	}

	public static void main(String[] args) {
		SpringApplication.run(IdentityProvisioningApplication.class, args);
	}

}
