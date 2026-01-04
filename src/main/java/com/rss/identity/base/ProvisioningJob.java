/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.base;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import com.rss.identity.model.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

/**
 * Simple JavaBean domain object representing a provisioning job.
 *
 */
@Entity
@Table(name = "provisioning_jobs")
public class ProvisioningJob extends BaseEntity {

	@Column(name = "job_date")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate date;

	@NotBlank
	private String description;

	/**
	 * Creates a new instance of ProvisioningJob for the current date
	 */
	public ProvisioningJob() {
		this.date = LocalDate.now();
	}

	public LocalDate getDate() {
		return this.date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
