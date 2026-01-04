/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.legacy;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledInNativeImage;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Test class for {@link UserTypeFormatter}
 *
 */
@ExtendWith(MockitoExtension.class)
@DisabledInNativeImage
class UserTypeFormatterTests {

	@Mock
	private UserTypeRepository types;

	private UserTypeFormatter userTypeFormatter;

	@BeforeEach
	void setup() {
		this.userTypeFormatter = new UserTypeFormatter(types);
	}

	@Test
	void testPrint() {
		UserType userType = new UserType();
		userType.setName("Vendor");
		String userTypeName = this.userTypeFormatter.print(userType, Locale.ENGLISH);
		assertThat(userTypeName).isEqualTo("Vendor");
	}

	@Test
	void shouldParse() throws ParseException {
		given(types.findUserTypes()).willReturn(makeUserTypes());
		UserType userType = userTypeFormatter.parse("Part-Time", Locale.ENGLISH);
		assertThat(userType.getName()).isEqualTo("Part-Time");
	}

	@Test
	void shouldThrowParseException() {
		given(types.findUserTypes()).willReturn(makeUserTypes());
		Assertions.assertThrows(ParseException.class, () -> {
			userTypeFormatter.parse("InvalidType", Locale.ENGLISH);
		});
	}

	/**
	 * Helper method to produce some sample user types just for test purpose
	 * @return {@link Collection} of {@link UserType}
	 */
	private List<UserType> makeUserTypes() {
		List<UserType> userTypes = new ArrayList<>();
		userTypes.add(new UserType() {
			{
				setName("Contractor");
			}
		});
		userTypes.add(new UserType() {
			{
				setName("Part-Time");
			}
		});
		return userTypes;
	}

}
