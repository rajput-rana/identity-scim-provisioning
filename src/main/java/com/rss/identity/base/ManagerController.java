/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.base;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import jakarta.validation.Valid;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 */
@Controller
class ManagerController {

	private static final String VIEWS_MANAGER_CREATE_OR_UPDATE_FORM = "managers/createOrUpdateManagerForm";

	private final ManagerRepository managers;

	public ManagerController(ManagerRepository managers) {
		this.managers = managers;
	}

	@InitBinder
	public void setAllowedFields(WebDataBinder dataBinder) {
		dataBinder.setDisallowedFields("id");
	}

	@ModelAttribute("manager")
	public Manager findManager(@PathVariable(name = "managerId", required = false) Integer managerId) {
		return managerId == null ? new Manager()
				: this.managers.findById(managerId)
					.orElseThrow(() -> new IllegalArgumentException("Manager not found with id: " + managerId
							+ ". Please ensure the ID is correct " + "and the manager exists in the database."));
	}

	@GetMapping("/managers/new")
	public String initCreationForm() {
		return VIEWS_MANAGER_CREATE_OR_UPDATE_FORM;
	}

	@PostMapping("/managers/new")
	public String processCreationForm(@Valid Manager manager, BindingResult result, RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
			redirectAttributes.addFlashAttribute("error", "There was an error in creating the manager.");
			return VIEWS_MANAGER_CREATE_OR_UPDATE_FORM;
		}

		this.managers.save(manager);
		redirectAttributes.addFlashAttribute("message", "New Manager Created");
		return "redirect:/managers/" + manager.getId();
	}

	@GetMapping("/managers/find")
	public String initFindForm() {
		return "managers/findManagers";
	}

	@GetMapping("/managers")
	public String processFindForm(@RequestParam(defaultValue = "1") int page, Manager manager, BindingResult result,
			Model model) {
		// allow parameterless GET request for /managers to return all records
		String lastName = manager.getLastName();
		if (lastName == null) {
			lastName = ""; // empty string signifies broadest possible search
		}

		// find managers by last name
		Page<Manager> managersResults = findPaginatedForManagersLastName(page, lastName);
		if (managersResults.isEmpty()) {
			// no managers found
			result.rejectValue("lastName", "notFound", "not found");
			return "managers/findManagers";
		}

		if (managersResults.getTotalElements() == 1) {
			// 1 manager found
			manager = managersResults.iterator().next();
			return "redirect:/managers/" + manager.getId();
		}

		// multiple managers found
		return addPaginationModel(page, model, managersResults);
	}

	private String addPaginationModel(int page, Model model, Page<Manager> paginated) {
		List<Manager> listManagers = paginated.getContent();
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", paginated.getTotalPages());
		model.addAttribute("totalItems", paginated.getTotalElements());
		model.addAttribute("listManagers", listManagers);
		return "managers/managersList";
	}

	private Page<Manager> findPaginatedForManagersLastName(int page, String lastname) {
		int pageSize = 5;
		Pageable pageable = PageRequest.of(page - 1, pageSize);
		return managers.findByLastNameStartingWith(lastname, pageable);
	}

	@GetMapping("/managers/{managerId}/edit")
	public String initUpdateManagerForm() {
		return VIEWS_MANAGER_CREATE_OR_UPDATE_FORM;
	}

	@PostMapping("/managers/{managerId}/edit")
	public String processUpdateManagerForm(@Valid Manager manager, BindingResult result, @PathVariable("managerId") int managerId,
			RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
			redirectAttributes.addFlashAttribute("error", "There was an error in updating the manager.");
			return VIEWS_MANAGER_CREATE_OR_UPDATE_FORM;
		}

		if (!Objects.equals(manager.getId(), managerId)) {
			result.rejectValue("id", "mismatch", "The manager ID in the form does not match the URL.");
			redirectAttributes.addFlashAttribute("error", "Manager ID mismatch. Please try again.");
			return "redirect:/managers/{managerId}/edit";
		}

		manager.setId(managerId);
		this.managers.save(manager);
		redirectAttributes.addFlashAttribute("message", "Manager Values Updated");
		return "redirect:/managers/{managerId}";
	}

	/**
	 * Custom handler for displaying a manager.
	 * @param managerId the ID of the manager to display
	 * @return a ModelMap with the model attributes for the view
	 */
	@GetMapping("/managers/{managerId}")
	public ModelAndView showManager(@PathVariable("managerId") int managerId) {
		ModelAndView mav = new ModelAndView("managers/managerDetails");
		Optional<Manager> optionalManager = this.managers.findById(managerId);
		Manager manager = optionalManager.orElseThrow(() -> new IllegalArgumentException(
				"Manager not found with id: " + managerId + ". Please ensure the ID is correct "));
		mav.addObject(manager);
		return mav;
	}

}
