/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.base;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository class for <code>Manager</code> domain objects. All method names are compliant
 * with Spring Data naming conventions so this interface can easily be extended for Spring
 * Data. See:
 * https://docs.spring.io/spring-data/jpa/docs/current/reference/html/#repositories.query-methods.query-creation
 *
 */
public interface ManagerRepository extends JpaRepository<Manager, Integer> {

	/**
	 * Retrieve {@link Manager}s from the data store by last name, returning all managers
	 * whose last name <i>starts</i> with the given name.
	 * @param lastName Value to search for
	 * @return a Collection of matching {@link Manager}s (or an empty Collection if none
	 * found)
	 */
	Page<Manager> findByLastNameStartingWith(String lastName, Pageable pageable);

	/**
	 * Retrieve a {@link Manager} from the data store by id.
	 * <p>
	 * This method returns an {@link Optional} containing the {@link Manager} if found. If
	 * no {@link Manager} is found with the provided id, it will return an empty
	 * {@link Optional}.
	 * </p>
	 * @param id the id to search for
	 * @return an {@link Optional} containing the {@link Manager} if found, or an empty
	 * {@link Optional} if not found.
	 * @throws IllegalArgumentException if the id is null (assuming null is not a valid
	 * input for id)
	 */
	Optional<Manager> findById(Integer id);

}
