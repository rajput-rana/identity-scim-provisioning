/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.legacy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledInNativeImage;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.validation.Errors;
import org.springframework.validation.MapBindingResult;

import java.time.LocalDate;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import com.rss.identity.base.UserValidator;
import com.rss.identity.base.User;
import com.rss.identity.base.UserType;

/**
 * Test class for {@link UserValidator}
 *
 */
@ExtendWith(MockitoExtension.class)
@DisabledInNativeImage
public class UserValidatorTests {

	private UserValidator userValidator;

	private User user;

	private UserType userType;

	private Errors errors;

	private static final String userName = "Buddy";

	private static final String userTypeName = "Contractor";

	private static final LocalDate userBirthDate = LocalDate.of(1990, 1, 1);

	@BeforeEach
	void setUp() {
		userValidator = new UserValidator();
		user = new User();
		userType = new UserType();
		errors = new MapBindingResult(new HashMap<>(), "user");
	}

	@Test
	void testValidate() {
		userType.setName(userTypeName);
		user.setName(userName);
		user.setType(userType);
		user.setBirthDate(userBirthDate);

		userValidator.validate(user, errors);

		assertFalse(errors.hasErrors());
	}

	@Nested
	class ValidateHasErrors {

		@Test
		void testValidateWithInvalidUserName() {
			userType.setName(userTypeName);
			user.setName("");
			user.setType(userType);
			user.setBirthDate(userBirthDate);

			userValidator.validate(user, errors);

			assertTrue(errors.hasFieldErrors("name"));
		}

		@Test
		void testValidateWithInvalidUserType() {
			user.setName(userName);
			user.setType(null);
			user.setBirthDate(userBirthDate);

			userValidator.validate(user, errors);

			assertTrue(errors.hasFieldErrors("type"));
		}

		@Test
		void testValidateWithInvalidBirthDate() {
			userType.setName(userTypeName);
			user.setName(userName);
			user.setType(userType);
			user.setBirthDate(null);

			userValidator.validate(user, errors);

			assertTrue(errors.hasFieldErrors("birthDate"));
		}

	}

}
