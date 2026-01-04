/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.administrator;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

/**
 * Repository class for <code>Administrator</code> domain objects All method names are compliant
 * with Spring Data naming conventions so this interface can easily be extended for Spring
 * Data. See:
 * https://docs.spring.io/spring-data/jpa/docs/current/reference/html/#repositories.query-methods.query-creation
 *
 */
public interface AdministratorRepository extends Repository<Administrator, Integer> {

	/**
	 * Retrieve all <code>Administrator</code>s from the data store.
	 * @return a <code>Collection</code> of <code>Administrator</code>s
	 */
	@Transactional(readOnly = true)
	@Cacheable("administrators")
	Collection<Administrator> findAll() throws DataAccessException;

	/**
	 * Retrieve all <code>Administrator</code>s from data store in Pages
	 * @param pageable
	 * @return
	 * @throws DataAccessException
	 */
	@Transactional(readOnly = true)
	@Cacheable("administrators")
	Page<Administrator> findAll(Pageable pageable) throws DataAccessException;

}
