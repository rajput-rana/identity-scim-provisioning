/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.base;

import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 */
@Controller
class ProvisioningJobController {

	private final ManagerRepository managers;

	public ProvisioningJobController(ManagerRepository managers) {
		this.managers = managers;
	}

	@InitBinder
	public void setAllowedFields(WebDataBinder dataBinder) {
		dataBinder.setDisallowedFields("id");
	}

	/**
	 * Called before each and every @RequestMapping annotated method. 2 goals: - Make sure
	 * we always have fresh data - Since we do not use the session scope, make sure that
	 * User object always has an id (Even though id is not part of the form fields)
	 * @param userId
	 * @return User
	 */
	@ModelAttribute("provisioningJob")
	public ProvisioningJob loadUserWithProvisioningJob(@PathVariable("managerId") int managerId, @PathVariable("userId") int userId,
			Map<String, Object> model) {
		Optional<Manager> optionalManager = managers.findById(managerId);
		Manager manager = optionalManager.orElseThrow(() -> new IllegalArgumentException(
				"Manager not found with id: " + managerId + ". Please ensure the ID is correct "));

		User user = manager.getUser(userId);
		if (user == null) {
			throw new IllegalArgumentException(
					"User with id " + userId + " not found for manager with id " + managerId + ".");
		}
		model.put("user", user);
		model.put("manager", manager);

		ProvisioningJob provisioningJob = new ProvisioningJob();
		user.addProvisioningJob(provisioningJob);
		return provisioningJob;
	}

	// Spring MVC calls method loadUserWithProvisioningJob(...) before initNewProvisioningJobForm is
	// called
	@GetMapping("/managers/{managerId}/users/{userId}/provisioningJobs/new")
	public String initNewProvisioningJobForm() {
		return "users/createOrUpdateProvisioningJobForm";
	}

	// Spring MVC calls method loadUserWithProvisioningJob(...) before processNewProvisioningJobForm is
	// called
	@PostMapping("/managers/{managerId}/users/{userId}/provisioningJobs/new")
	public String processNewProvisioningJobForm(@ModelAttribute Manager manager, @PathVariable int userId, @Valid ProvisioningJob provisioningJob,
			BindingResult result, RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
			return "users/createOrUpdateProvisioningJobForm";
		}

		manager.addProvisioningJob(userId, provisioningJob);
		this.managers.save(manager);
		redirectAttributes.addFlashAttribute("message", "Your provisioning job has been booked");
		return "redirect:/managers/{managerId}";
	}

}
