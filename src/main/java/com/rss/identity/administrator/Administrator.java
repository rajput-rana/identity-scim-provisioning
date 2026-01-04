/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.administrator;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.rss.identity.model.NamedEntity;
import com.rss.identity.model.Person;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.xml.bind.annotation.XmlElement;

/**
 * Simple JavaBean domain object representing an administrator.
 *
 */
@Entity
@Table(name = "administrators")
public class Administrator extends Person {

	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name = "administrator_skills", joinColumns = @JoinColumn(name = "administrator_id"),
			inverseJoinColumns = @JoinColumn(name = "skill_id"))
	private Set<Skill> skills;

	protected Set<Skill> getSkillsInternal() {
		if (this.skills == null) {
			this.skills = new HashSet<>();
		}
		return this.skills;
	}

	@XmlElement
	public List<Skill> getSkills() {
		return getSkillsInternal().stream()
			.sorted(Comparator.comparing(NamedEntity::getName))
			.collect(Collectors.toList());
	}

	public int getNrOfSkills() {
		return getSkillsInternal().size();
	}

	public void addSkill(Skill skill) {
		getSkillsInternal().add(skill);
	}

}
