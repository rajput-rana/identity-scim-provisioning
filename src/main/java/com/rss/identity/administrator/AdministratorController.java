/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.administrator;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 */
@Controller
class AdministratorController {

	private final AdministratorRepository administratorRepository;

	public AdministratorController(AdministratorRepository administratorRepository) {
		this.administratorRepository = administratorRepository;
	}

	@GetMapping("/administrators.html")
	public String showAdministratorList(@RequestParam(defaultValue = "1") int page, Model model) {
		// Here we are returning an object of type 'Administrators' rather than a collection of Administrator
		// objects so it is simpler for Object-Xml mapping
		Administrators administrators = new Administrators();
		Page<Administrator> paginated = findPaginated(page);
		administrators.getAdministratorList().addAll(paginated.toList());
		return addPaginationModel(page, paginated, model);
	}

	private String addPaginationModel(int page, Page<Administrator> paginated, Model model) {
		List<Administrator> listAdministrators = paginated.getContent();
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", paginated.getTotalPages());
		model.addAttribute("totalItems", paginated.getTotalElements());
		model.addAttribute("listAdministrators", listAdministrators);
		return "administrators/administratorList";
	}

	private Page<Administrator> findPaginated(int page) {
		int pageSize = 5;
		Pageable pageable = PageRequest.of(page - 1, pageSize);
		return administratorRepository.findAll(pageable);
	}

	@GetMapping({ "/administrators" })
	public @ResponseBody Administrators showResourcesAdministratorList() {
		// Here we are returning an object of type 'Administrators' rather than a collection of Administrator
		// objects so it is simpler for JSon/Object mapping
		Administrators administrators = new Administrators();
		administrators.getAdministratorList().addAll(this.administratorRepository.findAll());
		return administrators;
	}

}
