/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.legacy;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledInNativeImage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.aot.DisabledInAotMode;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;
import com.rss.identity.base.ProvisioningJobController;
import com.rss.identity.base.ManagerRepository;
import com.rss.identity.base.Manager;
import com.rss.identity.base.User;

/**
 * Test class for {@link ProvisioningJobController}
 *
 */
@WebMvcTest(ProvisioningJobController.class)
@DisabledInNativeImage
@DisabledInAotMode
class ProvisioningJobControllerTests {

	private static final int TEST_MANAGER_ID = 1;

	private static final int TEST_USER_ID = 1;

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private ManagerRepository managers;

	@BeforeEach
	void init() {
		Manager manager = new Manager();
		User user = new User();
		manager.addUser(user);
		user.setId(TEST_USER_ID);
		given(this.managers.findById(TEST_MANAGER_ID)).willReturn(Optional.of(manager));
	}

	@Test
	void testInitNewProvisioningJobForm() throws Exception {
		mockMvc.perform(get("/managers/{managerId}/users/{userId}/provisioningJobs/new", TEST_MANAGER_ID, TEST_USER_ID))
			.andExpect(status().isOk())
			.andExpect(view().name("users/createOrUpdateProvisioningJobForm"));
	}

	@Test
	void testProcessNewProvisioningJobFormSuccess() throws Exception {
		mockMvc
			.perform(post("/managers/{managerId}/users/{userId}/provisioningJobs/new", TEST_MANAGER_ID, TEST_USER_ID)
				.param("name", "George")
				.param("description", "ProvisioningJob Description"))
			.andExpect(status().is3xxRedirection())
			.andExpect(view().name("redirect:/managers/{managerId}"));
	}

	@Test
	void testProcessNewProvisioningJobFormHasErrors() throws Exception {
		mockMvc
			.perform(post("/managers/{managerId}/users/{userId}/provisioningJobs/new", TEST_MANAGER_ID, TEST_USER_ID).param("name",
					"George"))
			.andExpect(model().attributeHasErrors("provisioningJob"))
			.andExpect(status().isOk())
			.andExpect(view().name("users/createOrUpdateProvisioningJobForm"));
	}

}
