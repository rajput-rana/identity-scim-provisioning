/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.base;

import com.rss.identity.model.NamedEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 */
@Entity
@Table(name = "types")
public class UserType extends NamedEntity {

}
