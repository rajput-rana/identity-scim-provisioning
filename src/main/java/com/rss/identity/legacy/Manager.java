/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.legacy;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.core.style.ToStringCreator;
import com.rss.identity.model.Person;
import org.springframework.util.Assert;
import com.rss.identity.base.User;
import com.rss.identity.base.ProvisioningJob;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotBlank;

/**
 * Simple JavaBean domain object representing a manager.
 */
@Entity
@Table(name = "managers")
public class Manager extends Person {

	@Column
	@NotBlank
	private String address;

	@Column
	@NotBlank
	private String city;

	@Column
	@NotBlank
	@Pattern(regexp = "\\d{10}", message = "{telephone.invalid}")
	private String telephone;

	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "manager_id")
	@OrderBy("name")
	private final List<User> users = new ArrayList<>();

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCity() {
		return this.city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getTelephone() {
		return this.telephone;
	}

	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

	public List<User> getUsers() {
		return this.users;
	}

	public void addUser(User user) {
		if (user.isNew()) {
			getUsers().add(user);
		}
	}

	/**
	 * Return the User with the given name, or null if none found for this Manager.
	 * @param name to test
	 * @return the User with the given name, or null if no such User exists for this Manager
	 */
	public User getUser(String name) {
		return getUser(name, false);
	}

	/**
	 * Return the User with the given id, or null if none found for this Manager.
	 * @param id to test
	 * @return the User with the given id, or null if no such User exists for this Manager
	 */
	public User getUser(Integer id) {
		for (User user : getUsers()) {
			if (!user.isNew()) {
				Integer compId = user.getId();
				if (Objects.equals(compId, id)) {
					return user;
				}
			}
		}
		return null;
	}

	/**
	 * Return the User with the given name, or null if none found for this Manager.
	 * @param name to test
	 * @param ignoreNew whether to ignore new users (users that are not saved yet)
	 * @return the User with the given name, or null if no such User exists for this Manager
	 */
	public User getUser(String name, boolean ignoreNew) {
		for (User user : getUsers()) {
			String compName = user.getName();
			if (compName != null && compName.equalsIgnoreCase(name)) {
				if (!ignoreNew || !user.isNew()) {
					return user;
				}
			}
		}
		return null;
	}

	@Override
	public String toString() {
		return new ToStringCreator(this).append("id", this.getId())
			.append("new", this.isNew())
			.append("lastName", this.getLastName())
			.append("firstName", this.getFirstName())
			.append("address", this.address)
			.append("city", this.city)
			.append("telephone", this.telephone)
			.toString();
	}

	/**
	 * Adds the given {@link ProvisioningJob} to the {@link User} with the given identifier.
	 * @param userId the identifier of the {@link User}, must not be {@literal null}.
	 * @param provisioningJob the provisioning job to add, must not be {@literal null}.
	 */
	public void addProvisioningJob(Integer userId, ProvisioningJob provisioningJob) {

		Assert.notNull(userId, "User identifier must not be null!");
		Assert.notNull(provisioningJob, "ProvisioningJob must not be null!");

		User user = getUser(userId);

		Assert.notNull(user, "Invalid User identifier!");

		user.addProvisioningJob(provisioningJob);
	}

}
