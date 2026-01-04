/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.rss.identity.base.Manager;
import com.rss.identity.base.ManagerRepository;
import com.rss.identity.base.User;
import com.rss.identity.base.UserType;
import com.rss.identity.base.UserTypeRepository;
import com.rss.identity.base.ProvisioningJob;
import com.rss.identity.administrator.Administrator;
import com.rss.identity.administrator.AdministratorRepository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration test of the Service and the Repository layer.
 * <p>
 * ClinicServiceSpringDataJpaTests subclasses benefit from the following services provided
 * by the Spring TestContext Framework:
 * </p>
 * <ul>
 * <li><strong>Spring IoC container caching</strong> which spares us unnecessary set up
 * time between test execution.</li>
 * <li><strong>Dependency Injection</strong> of test fixture instances, meaning that we
 * don't need to perform application context lookups. See the use of
 * {@link Autowired @Autowired} on the <code> </code> instance variable, which uses
 * autowiring <em>by type</em>.
 * <li><strong>Transaction management</strong>, meaning each test method is executed in
 * its own transaction, which is automatically rolled back by default. Thus, even if tests
 * insert or otherwise change database state, there is no need for a teardown or cleanup
 * script.
 * <li>An {@link org.springframework.context.ApplicationContext ApplicationContext} is
 * also inherited and can be used for explicit bean lookup if necessary.</li>
 * </ul>
 *
 */
@DataJpaTest
// Ensure that if the mysql profile is active we connect to the real database:
@AutoConfigureTestDatabase(replace = Replace.NONE)
// @TestPropertySource("/application-postgres.properties")
class ClinicServiceTests {

	@Autowired
	protected ManagerRepository managers;

	@Autowired
	protected UserTypeRepository types;

	@Autowired
	protected AdministratorRepository administrators;

	private final Pageable pageable = Pageable.unpaged();

	@Test
	void shouldFindManagersByLastName() {
		Page<Manager> managers = this.managers.findByLastNameStartingWith("Davis", pageable);
		assertThat(managers).hasSize(2);

		managers = this.managers.findByLastNameStartingWith("Daviss", pageable);
		assertThat(managers).isEmpty();
	}

	@Test
	void shouldFindSingleManagerWithUser() {
		Optional<Manager> optionalManager = this.managers.findById(1);
		assertThat(optionalManager).isPresent();
		Manager manager = optionalManager.get();
		assertThat(manager.getLastName()).startsWith("Franklin");
		assertThat(manager.getUsers()).hasSize(1);
		assertThat(manager.getUsers().get(0).getType()).isNotNull();
		assertThat(manager.getUsers().get(0).getType().getName()).isEqualTo("permanent");
	}

	@Test
	@Transactional
	void shouldInsertManager() {
		Page<Manager> managers = this.managers.findByLastNameStartingWith("Schultz", pageable);
		int found = (int) managers.getTotalElements();

		Manager manager = new Manager();
		manager.setFirstName("Sam");
		manager.setLastName("Schultz");
		manager.setAddress("4, Evans Street");
		manager.setCity("Wollongong");
		manager.setTelephone("4444444444");
		this.managers.save(manager);
		assertThat(manager.getId()).isNotZero();

		managers = this.managers.findByLastNameStartingWith("Schultz", pageable);
		assertThat(managers.getTotalElements()).isEqualTo(found + 1);
	}

	@Test
	@Transactional
	void shouldUpdateManager() {
		Optional<Manager> optionalManager = this.managers.findById(1);
		assertThat(optionalManager).isPresent();
		Manager manager = optionalManager.get();
		String oldLastName = manager.getLastName();
		String newLastName = oldLastName + "X";

		manager.setLastName(newLastName);
		this.managers.save(manager);

		// retrieving new name from database
		optionalManager = this.managers.findById(1);
		assertThat(optionalManager).isPresent();
		manager = optionalManager.get();
		assertThat(manager.getLastName()).isEqualTo(newLastName);
	}

	@Test
	void shouldFindAllUserTypes() {
		Collection<UserType> userTypes = this.types.findUserTypes();

		UserType userType1 = EntityUtils.getById(userTypes, UserType.class, 1);
		assertThat(userType1.getName()).isEqualTo("permanent");
		UserType userType4 = EntityUtils.getById(userTypes, UserType.class, 4);
		assertThat(userType4.getName()).isEqualTo("consultant");
	}

	@Test
	@Transactional
	void shouldInsertUserIntoDatabaseAndGenerateId() {
		Optional<Manager> optionalManager = this.managers.findById(6);
		assertThat(optionalManager).isPresent();
		Manager manager6 = optionalManager.get();

		int found = manager6.getUsers().size();

		User user = new User();
		user.setName("john");
		Collection<UserType> types = this.types.findUserTypes();
		user.setType(EntityUtils.getById(types, UserType.class, 2));
		user.setBirthDate(LocalDate.now());
		manager6.addUser(user);
		assertThat(manager6.getUsers()).hasSize(found + 1);

		this.managers.save(manager6);

		optionalManager = this.managers.findById(6);
		assertThat(optionalManager).isPresent();
		manager6 = optionalManager.get();
		assertThat(manager6.getUsers()).hasSize(found + 1);
		// checks that id has been generated
		user = manager6.getUser("john");
		assertThat(user.getId()).isNotNull();
	}

	@Test
	@Transactional
	void shouldUpdateUserName() {
		Optional<Manager> optionalManager = this.managers.findById(6);
		assertThat(optionalManager).isPresent();
		Manager manager6 = optionalManager.get();

		User user7 = manager6.getUser(7);
		String oldName = user7.getName();

		String newName = oldName + "X";
		user7.setName(newName);
		this.managers.save(manager6);

		optionalManager = this.managers.findById(6);
		assertThat(optionalManager).isPresent();
		manager6 = optionalManager.get();
		user7 = manager6.getUser(7);
		assertThat(user7.getName()).isEqualTo(newName);
	}

	@Test
	void shouldFindAdministrators() {
		Collection<Administrator> administrators = this.administrators.findAll();

		Administrator administrator = EntityUtils.getById(administrators, Administrator.class, 3);
		assertThat(administrator.getLastName()).isEqualTo("Douglas");
		assertThat(administrator.getNrOfSkills()).isEqualTo(2);
		assertThat(administrator.getSkills().get(0).getName()).isEqualTo("identity verification");
		assertThat(administrator.getSkills().get(1).getName()).isEqualTo("access control");
	}

	@Test
	@Transactional
	void shouldAddNewProvisioningJobForUser() {
		Optional<Manager> optionalManager = this.managers.findById(6);
		assertThat(optionalManager).isPresent();
		Manager manager6 = optionalManager.get();

		User user7 = manager6.getUser(7);
		int found = user7.getProvisioningJobs().size();
		ProvisioningJob provisioningJob = new ProvisioningJob();
		provisioningJob.setDescription("test");

		manager6.addProvisioningJob(user7.getId(), provisioningJob);
		this.managers.save(manager6);

		assertThat(user7.getProvisioningJobs()) //
			.hasSize(found + 1) //
			.allMatch(value -> value.getId() != null);
	}

	@Test
	void shouldFindProvisioningJobsByUserId() {
		Optional<Manager> optionalManager = this.managers.findById(6);
		assertThat(optionalManager).isPresent();
		Manager manager6 = optionalManager.get();

		User user7 = manager6.getUser(7);
		Collection<ProvisioningJob> provisioningJobs = user7.getProvisioningJobs();

		assertThat(provisioningJobs) //
			.hasSize(2) //
			.element(0)
			.extracting(ProvisioningJob::getDate)
			.isNotNull();
	}

}
