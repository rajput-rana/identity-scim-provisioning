/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.legacy;

import java.time.LocalDate;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

import org.springframework.format.annotation.DateTimeFormat;
import com.rss.identity.model.NamedEntity;
import com.rss.identity.base.UserType;
import com.rss.identity.base.ProvisioningJob;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

/**
 * Simple business object representing a user.
 */
@Entity
@Table(name = "users")
public class User extends NamedEntity {

	@Column
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate birthDate;

	@ManyToOne
	@JoinColumn(name = "type_id")
	private UserType type;

	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "user_id")
	@OrderBy("date ASC")
	private final Set<ProvisioningJob> provisioningJobs = new LinkedHashSet<>();

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public LocalDate getBirthDate() {
		return this.birthDate;
	}

	public UserType getType() {
		return this.type;
	}

	public void setType(UserType type) {
		this.type = type;
	}

	public Collection<ProvisioningJob> getProvisioningJobs() {
		return this.provisioningJobs;
	}

	public void addProvisioningJob(ProvisioningJob provisioningJob) {
		getProvisioningJobs().add(provisioningJob);
	}

}
