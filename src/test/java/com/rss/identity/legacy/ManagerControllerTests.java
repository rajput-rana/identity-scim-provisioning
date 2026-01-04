/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.legacy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledInNativeImage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.aot.DisabledInAotMode;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasProperty;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.rss.identity.base.ManagerController;
import com.rss.identity.base.ManagerRepository;
import com.rss.identity.base.Manager;
import com.rss.identity.base.User;
import com.rss.identity.base.UserType;
import com.rss.identity.base.ProvisioningJob;

/**
 * Test class for {@link ManagerController}
 *
 */
@WebMvcTest(ManagerController.class)
@DisabledInNativeImage
@DisabledInAotMode
class ManagerControllerTests {

	private static final int TEST_MANAGER_ID = 1;

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private ManagerRepository managers;

	private Manager george() {
		Manager george = new Manager();
		george.setId(TEST_MANAGER_ID);
		george.setFirstName("George");
		george.setLastName("Franklin");
		george.setAddress("110 W. Liberty St.");
		george.setCity("Madison");
		george.setTelephone("6085551023");
		User max = new User();
		UserType dog = new UserType();
		dog.setName("contractor");
		max.setType(dog);
		max.setName("Max");
		max.setBirthDate(LocalDate.now());
		george.addUser(max);
		max.setId(1);
		return george;
	}

	@BeforeEach
	void setup() {

		Manager george = george();
		given(this.managers.findByLastNameStartingWith(eq("Franklin"), any(Pageable.class)))
			.willReturn(new PageImpl<>(List.of(george)));

		given(this.managers.findById(TEST_MANAGER_ID)).willReturn(Optional.of(george));
		ProvisioningJob provisioningJob = new ProvisioningJob();
		provisioningJob.setDate(LocalDate.now());
		george.getUser("Max").getProvisioningJobs().add(provisioningJob);

	}

	@Test
	void testInitCreationForm() throws Exception {
		mockMvc.perform(get("/managers/new"))
			.andExpect(status().isOk())
			.andExpect(model().attributeExists("manager"))
			.andExpect(view().name("managers/createOrUpdateTenantForm"));
	}

	@Test
	void testProcessCreationFormSuccess() throws Exception {
		mockMvc
			.perform(post("/managers/new").param("firstName", "Joe")
				.param("lastName", "Bloggs")
				.param("address", "123 Caramel Street")
				.param("city", "London")
				.param("telephone", "1316761638"))
			.andExpect(status().is3xxRedirection());
	}

	@Test
	void testProcessCreationFormHasErrors() throws Exception {
		mockMvc
			.perform(post("/managers/new").param("firstName", "Joe").param("lastName", "Bloggs").param("city", "London"))
			.andExpect(status().isOk())
			.andExpect(model().attributeHasErrors("manager"))
			.andExpect(model().attributeHasFieldErrors("manager", "address"))
			.andExpect(model().attributeHasFieldErrors("manager", "telephone"))
			.andExpect(view().name("managers/createOrUpdateTenantForm"));
	}

	@Test
	void testInitFindForm() throws Exception {
		mockMvc.perform(get("/managers/find"))
			.andExpect(status().isOk())
			.andExpect(model().attributeExists("manager"))
			.andExpect(view().name("managers/findTenants"));
	}

	@Test
	void testProcessFindFormSuccess() throws Exception {
		Page<Manager> tasks = new PageImpl<>(List.of(george(), new Manager()));
		when(this.managers.findByLastNameStartingWith(anyString(), any(Pageable.class))).thenReturn(tasks);
		mockMvc.perform(get("/managers?page=1")).andExpect(status().isOk()).andExpect(view().name("managers/tenantsList"));
	}

	@Test
	void testProcessFindFormByLastName() throws Exception {
		Page<Manager> tasks = new PageImpl<>(List.of(george()));
		when(this.managers.findByLastNameStartingWith(eq("Franklin"), any(Pageable.class))).thenReturn(tasks);
		mockMvc.perform(get("/managers?page=1").param("lastName", "Franklin"))
			.andExpect(status().is3xxRedirection())
			.andExpect(view().name("redirect:/managers/" + TEST_MANAGER_ID));
	}

	@Test
	void testProcessFindFormNoManagersFound() throws Exception {
		Page<Manager> tasks = new PageImpl<>(List.of());
		when(this.managers.findByLastNameStartingWith(eq("Unknown Surname"), any(Pageable.class))).thenReturn(tasks);
		mockMvc.perform(get("/managers?page=1").param("lastName", "Unknown Surname"))
			.andExpect(status().isOk())
			.andExpect(model().attributeHasFieldErrors("manager", "lastName"))
			.andExpect(model().attributeHasFieldErrorCode("manager", "lastName", "notFound"))
			.andExpect(view().name("managers/findTenants"));

	}

	@Test
	void testInitUpdateManagerForm() throws Exception {
		mockMvc.perform(get("/managers/{tenantId}/edit", TEST_MANAGER_ID))
			.andExpect(status().isOk())
			.andExpect(model().attributeExists("manager"))
			.andExpect(model().attribute("manager", hasProperty("lastName", is("Franklin"))))
			.andExpect(model().attribute("manager", hasProperty("firstName", is("George"))))
			.andExpect(model().attribute("manager", hasProperty("address", is("110 W. Liberty St."))))
			.andExpect(model().attribute("manager", hasProperty("city", is("Madison"))))
			.andExpect(model().attribute("manager", hasProperty("telephone", is("6085551023"))))
			.andExpect(view().name("managers/createOrUpdateTenantForm"));
	}

	@Test
	void testProcessUpdateManagerFormSuccess() throws Exception {
		mockMvc
			.perform(post("/managers/{tenantId}/edit", TEST_MANAGER_ID).param("firstName", "Joe")
				.param("lastName", "Bloggs")
				.param("address", "123 Caramel Street")
				.param("city", "London")
				.param("telephone", "1616291589"))
			.andExpect(status().is3xxRedirection())
			.andExpect(view().name("redirect:/managers/{tenantId}"));
	}

	@Test
	void testProcessUpdateManagerFormUnchangedSuccess() throws Exception {
		mockMvc.perform(post("/managers/{tenantId}/edit", TEST_MANAGER_ID))
			.andExpect(status().is3xxRedirection())
			.andExpect(view().name("redirect:/managers/{tenantId}"));
	}

	@Test
	void testProcessUpdateManagerFormHasErrors() throws Exception {
		mockMvc
			.perform(post("/managers/{tenantId}/edit", TEST_MANAGER_ID).param("firstName", "Joe")
				.param("lastName", "Bloggs")
				.param("address", "")
				.param("telephone", ""))
			.andExpect(status().isOk())
			.andExpect(model().attributeHasErrors("manager"))
			.andExpect(model().attributeHasFieldErrors("manager", "address"))
			.andExpect(model().attributeHasFieldErrors("manager", "telephone"))
			.andExpect(view().name("managers/createOrUpdateTenantForm"));
	}

	@Test
	void testShowManager() throws Exception {
		mockMvc.perform(get("/managers/{tenantId}", TEST_MANAGER_ID))
			.andExpect(status().isOk())
			.andExpect(model().attribute("manager", hasProperty("lastName", is("Franklin"))))
			.andExpect(model().attribute("manager", hasProperty("firstName", is("George"))))
			.andExpect(model().attribute("manager", hasProperty("address", is("110 W. Liberty St."))))
			.andExpect(model().attribute("manager", hasProperty("city", is("Madison"))))
			.andExpect(model().attribute("manager", hasProperty("telephone", is("6085551023"))))
			.andExpect(model().attribute("manager", hasProperty("users", not(empty()))))
			.andExpect(model().attribute("manager",
					hasProperty("users", hasItem(hasProperty("provisioningJobs", hasSize(greaterThan(0)))))))
			.andExpect(view().name("managers/tenantDetails"));
	}

	@Test
							public void testProcessUpdateManagerFormWithIdMismatch() throws Exception {
		int pathManagerId = 1;

		Manager manager = new Manager();
		manager.setId(2);
		manager.setFirstName("John");
		manager.setLastName("Doe");
		manager.setAddress("Center Street");
		manager.setCity("New York");
		manager.setTelephone("0123456789");

		when(managers.findById(pathManagerId)).thenReturn(Optional.of(manager));

		mockMvc.perform(MockMvcRequestBuilders.post("/managers/{tenantId}/edit", pathManagerId).flashAttr("manager", manager))
			.andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/managers/" + pathManagerId + "/edit"))
			.andExpect(flash().attributeExists("error"));
	}

}
