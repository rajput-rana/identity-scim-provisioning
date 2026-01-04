/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.administrator;

import org.assertj.core.util.Lists;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledInNativeImage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.context.aot.DisabledInAotMode;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Test class for the {@link AdministratorController}
 */

@WebMvcTest(AdministratorController.class)
@DisabledInNativeImage
@DisabledInAotMode
class AdministratorControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private AdministratorRepository administrators;

	private Administrator james() {
		Administrator james = new Administrator();
		james.setFirstName("James");
		james.setLastName("Carter");
		james.setId(1);
		return james;
	}

	private Administrator helen() {
		Administrator helen = new Administrator();
		helen.setFirstName("Helen");
		helen.setLastName("Leary");
		helen.setId(2);
		Skill securityManagement = new Skill();
		securityManagement.setId(1);
		securityManagement.setName("security management");
		helen.addSkill(securityManagement);
		return helen;
	}

	@BeforeEach
	void setup() {
		given(this.administrators.findAll()).willReturn(Lists.newArrayList(james(), helen()));
		given(this.administrators.findAll(any(Pageable.class)))
			.willReturn(new PageImpl<Administrator>(Lists.newArrayList(james(), helen())));

	}

	@Test
	void testShowAdministratorListHtml() throws Exception {

		mockMvc.perform(MockMvcRequestBuilders.get("/administrators.html?page=1"))
			.andExpect(status().isOk())
			.andExpect(model().attributeExists("listAdministrators"))
			.andExpect(view().name("administrators/administratorList"));

	}

	@Test
	void testShowResourcesAdministratorList() throws Exception {
		ResultActions actions = mockMvc.perform(get("/administrators").accept(MediaType.APPLICATION_JSON))
			.andExpect(status().isOk());
		actions.andExpect(content().contentType(MediaType.APPLICATION_JSON))
			.andExpect(jsonPath("$.administratorList[0].id").value(1));
	}

}
