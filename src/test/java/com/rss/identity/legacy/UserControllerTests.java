/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.legacy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledInNativeImage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.aot.DisabledInAotMode;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import com.rss.identity.base.UserController;
import com.rss.identity.base.ManagerRepository;
import com.rss.identity.base.UserTypeRepository;
import com.rss.identity.base.UserType;
import com.rss.identity.base.Manager;
import com.rss.identity.base.User;
import com.rss.identity.legacy.UserTypeFormatter;

/**
 * Test class for the {@link UserController}
 *
 */
@WebMvcTest(value = UserController.class,
		includeFilters = @ComponentScan.Filter(value = UserTypeFormatter.class, type = FilterType.ASSIGNABLE_TYPE))
@DisabledInNativeImage
@DisabledInAotMode
class UserControllerTests {

	private static final int TEST_MANAGER_ID = 1;

	private static final int TEST_USER_ID = 1;

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private ManagerRepository managers;

	@MockitoBean
	private UserTypeRepository types;

	@BeforeEach
	void setup() {
		UserType vendor = new UserType();
		vendor.setId(3);
		vendor.setName("vendor");
		given(this.types.findUserTypes()).willReturn(List.of(vendor));

		Manager manager = new Manager();
		User user = new User();
		User user2 = new User();
		manager.addUser(user);
		manager.addUser(user2);
		user.setId(TEST_USER_ID);
		user2.setId(TEST_USER_ID + 1);
		user.setName("john");
		user2.setName("jane");
		given(this.managers.findById(TEST_MANAGER_ID)).willReturn(Optional.of(manager));
	}

	@Test
	void testInitCreationForm() throws Exception {
		mockMvc.perform(get("/managers/{managerId}/users/new", TEST_MANAGER_ID))
			.andExpect(status().isOk())
			.andExpect(view().name("users/createOrUpdateUserForm"))
			.andExpect(model().attributeExists("user"));
	}

	@Test
	void testProcessCreationFormSuccess() throws Exception {
		mockMvc
			.perform(post("/managers/{managerId}/users/new", TEST_MANAGER_ID).param("name", "Betty")
				.param("type", "vendor")
				.param("birthDate", "2015-02-12"))
			.andExpect(status().is3xxRedirection())
			.andExpect(view().name("redirect:/managers/{managerId}"));
	}

	@Nested
	class ProcessCreationFormHasErrors {

		@Test
		void testProcessCreationFormWithBlankName() throws Exception {
			mockMvc
				.perform(post("/managers/{managerId}/users/new", TEST_MANAGER_ID).param("name", "\t \n")
					.param("birthDate", "2015-02-12"))
				.andExpect(model().attributeHasNoErrors("manager"))
				.andExpect(model().attributeHasErrors("user"))
				.andExpect(model().attributeHasFieldErrors("user", "name"))
				.andExpect(model().attributeHasFieldErrorCode("user", "name", "required"))
				.andExpect(status().isOk())
				.andExpect(view().name("users/createOrUpdateUserForm"));
		}

		@Test
		void testProcessCreationFormWithDuplicateName() throws Exception {
			mockMvc
				.perform(post("/managers/{managerId}/users/new", TEST_MANAGER_ID).param("name", "john")
					.param("birthDate", "2015-02-12"))
				.andExpect(model().attributeHasNoErrors("manager"))
				.andExpect(model().attributeHasErrors("user"))
				.andExpect(model().attributeHasFieldErrors("user", "name"))
				.andExpect(model().attributeHasFieldErrorCode("user", "name", "duplicate"))
				.andExpect(status().isOk())
				.andExpect(view().name("users/createOrUpdateUserForm"));
		}

		@Test
		void testProcessCreationFormWithMissingUserType() throws Exception {
			mockMvc
				.perform(post("/managers/{managerId}/users/new", TEST_MANAGER_ID).param("name", "Betty")
					.param("birthDate", "2015-02-12"))
				.andExpect(model().attributeHasNoErrors("manager"))
				.andExpect(model().attributeHasErrors("user"))
				.andExpect(model().attributeHasFieldErrors("user", "type"))
				.andExpect(model().attributeHasFieldErrorCode("user", "type", "required"))
				.andExpect(status().isOk())
				.andExpect(view().name("users/createOrUpdateUserForm"));
		}

		@Test
		void testProcessCreationFormWithInvalidBirthDate() throws Exception {
			LocalDate currentDate = LocalDate.now();
			String futureBirthDate = currentDate.plusMonths(1).toString();

			mockMvc
				.perform(post("/managers/{managerId}/users/new", TEST_MANAGER_ID).param("name", "Betty")
					.param("birthDate", futureBirthDate))
				.andExpect(model().attributeHasNoErrors("manager"))
				.andExpect(model().attributeHasErrors("user"))
				.andExpect(model().attributeHasFieldErrors("user", "birthDate"))
				.andExpect(model().attributeHasFieldErrorCode("user", "birthDate", "typeMismatch.birthDate"))
				.andExpect(status().isOk())
				.andExpect(view().name("users/createOrUpdateUserForm"));
		}

		@Test
		void testInitUpdateForm() throws Exception {
			mockMvc.perform(get("/managers/{managerId}/users/{userId}/edit", TEST_MANAGER_ID, TEST_USER_ID))
				.andExpect(status().isOk())
				.andExpect(model().attributeExists("user"))
				.andExpect(view().name("users/createOrUpdateUserForm"));
		}

	}

	@Test
	void testProcessUpdateFormSuccess() throws Exception {
		mockMvc
			.perform(post("/managers/{managerId}/users/{userId}/edit", TEST_MANAGER_ID, TEST_USER_ID).param("name", "Betty")
				.param("type", "vendor")
				.param("birthDate", "2015-02-12"))
			.andExpect(status().is3xxRedirection())
			.andExpect(view().name("redirect:/managers/{managerId}"));
	}

	@Nested
	class ProcessUpdateFormHasErrors {

		@Test
		void testProcessUpdateFormWithInvalidBirthDate() throws Exception {
			mockMvc
				.perform(post("/managers/{managerId}/users/{userId}/edit", TEST_MANAGER_ID, TEST_USER_ID).param("name", " ")
					.param("birthDate", "2015/02/12"))
				.andExpect(model().attributeHasNoErrors("manager"))
				.andExpect(model().attributeHasErrors("user"))
				.andExpect(model().attributeHasFieldErrors("user", "birthDate"))
				.andExpect(model().attributeHasFieldErrorCode("user", "birthDate", "typeMismatch"))
				.andExpect(view().name("users/createOrUpdateUserForm"));
		}

		@Test
		void testProcessUpdateFormWithBlankName() throws Exception {
			mockMvc
				.perform(post("/managers/{managerId}/users/{userId}/edit", TEST_MANAGER_ID, TEST_USER_ID).param("name", "  ")
					.param("birthDate", "2015-02-12"))
				.andExpect(model().attributeHasNoErrors("manager"))
				.andExpect(model().attributeHasErrors("user"))
				.andExpect(model().attributeHasFieldErrors("user", "name"))
				.andExpect(model().attributeHasFieldErrorCode("user", "name", "required"))
				.andExpect(view().name("users/createOrUpdateUserForm"));
		}

	}

}
