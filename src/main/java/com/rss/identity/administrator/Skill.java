/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.administrator;

import com.rss.identity.model.NamedEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Models an {@link Administrator Administrator's} skill (for example, security management).
 *
 */
@Entity
@Table(name = "skills")
public class Skill extends NamedEntity {

}
