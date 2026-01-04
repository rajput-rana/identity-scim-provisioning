/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.base;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 */
@Controller
@RequestMapping("/managers/{managerId}")
class UserController {

	private static final String VIEWS_USERS_CREATE_OR_UPDATE_FORM = "users/createOrUpdateUserForm";

	private final ManagerRepository managers;

	private final UserTypeRepository types;

	public UserController(ManagerRepository managers, UserTypeRepository types) {
		this.managers = managers;
		this.types = types;
	}

	@ModelAttribute("types")
	public Collection<UserType> populateUserTypes() {
		return this.types.findUserTypes();
	}

	@ModelAttribute("manager")
	public Manager findManager(@PathVariable("managerId") int managerId) {
		Optional<Manager> optionalManager = this.managers.findById(managerId);
		Manager manager = optionalManager.orElseThrow(() -> new IllegalArgumentException(
				"Manager not found with id: " + managerId + ". Please ensure the ID is correct "));
		return manager;
	}

	@ModelAttribute("user")
	public User findUser(@PathVariable("managerId") int managerId,
			@PathVariable(name = "userId", required = false) Integer userId) {

		if (userId == null) {
			return new User();
		}

		Optional<Manager> optionalManager = this.managers.findById(managerId);
		Manager manager = optionalManager.orElseThrow(() -> new IllegalArgumentException(
				"Manager not found with id: " + managerId + ". Please ensure the ID is correct "));
		return manager.getUser(userId);
	}

	@InitBinder("manager")
	public void initManagerBinder(WebDataBinder dataBinder) {
		dataBinder.setDisallowedFields("id");
	}

	@InitBinder("user")
	public void initUserBinder(WebDataBinder dataBinder) {
		dataBinder.setValidator(new UserValidator());
	}

	@GetMapping("/users/new")
	public String initCreationForm(Manager manager, ModelMap model) {
		User user = new User();
		manager.addUser(user);
		return VIEWS_USERS_CREATE_OR_UPDATE_FORM;
	}

	@PostMapping("/users/new")
	public String processCreationForm(Manager manager, @Valid User user, BindingResult result,
			RedirectAttributes redirectAttributes) {

		if (StringUtils.hasText(user.getName()) && user.isNew() && manager.getUser(user.getName(), true) != null)
			result.rejectValue("name", "duplicate", "already exists");

		LocalDate currentDate = LocalDate.now();
		if (user.getBirthDate() != null && user.getBirthDate().isAfter(currentDate)) {
			result.rejectValue("birthDate", "typeMismatch.birthDate");
		}

		if (result.hasErrors()) {
			return VIEWS_USERS_CREATE_OR_UPDATE_FORM;
		}

		manager.addUser(user);
		this.managers.save(manager);
		redirectAttributes.addFlashAttribute("message", "New User has been Added");
		return "redirect:/managers/{managerId}";
	}

	@GetMapping("/users/{userId}/edit")
	public String initUpdateForm() {
		return VIEWS_USERS_CREATE_OR_UPDATE_FORM;
	}

	@PostMapping("/users/{userId}/edit")
	public String processUpdateForm(Manager manager, @Valid User user, BindingResult result,
			RedirectAttributes redirectAttributes) {

		String userName = user.getName();

		// checking if the user name already exists for the manager
		if (StringUtils.hasText(userName)) {
			User existingUser = manager.getUser(userName, false);
			if (existingUser != null && !Objects.equals(existingUser.getId(), user.getId())) {
				result.rejectValue("name", "duplicate", "already exists");
			}
		}

		LocalDate currentDate = LocalDate.now();
		if (user.getBirthDate() != null && user.getBirthDate().isAfter(currentDate)) {
			result.rejectValue("birthDate", "typeMismatch.birthDate");
		}

		if (result.hasErrors()) {
			return VIEWS_USERS_CREATE_OR_UPDATE_FORM;
		}

		updateUserDetails(manager, user);
		redirectAttributes.addFlashAttribute("message", "User details has been edited");
		return "redirect:/managers/{managerId}";
	}

	/**
	 * Updates the user details if it exists or adds a new user to the manager.
	 * @param manager The manager of the user
	 * @param user The user with updated details
	 */
	private void updateUserDetails(Manager manager, User user) {
		Integer id = user.getId();
		Assert.state(id != null, "'user.getId()' must not be null");
		User existingUser = manager.getUser(id);
		if (existingUser != null) {
			// Update existing user's properties
			existingUser.setName(user.getName());
			existingUser.setBirthDate(user.getBirthDate());
			existingUser.setType(user.getType());
		}
		else {
			manager.addUser(user);
		}
		this.managers.save(manager);
	}

}
