/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.base;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repository class for <code>UserType</code> domain objects.
 */
public interface UserTypeRepository extends JpaRepository<UserType, Integer> {

	/**
	 * Retrieve all {@link UserType}s from the data store.
	 * @return a Collection of {@link UserType}s.
	 */
	@Query("SELECT utype FROM UserType utype ORDER BY utype.name")
	List<UserType> findUserTypes();

}
