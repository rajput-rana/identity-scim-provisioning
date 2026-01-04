/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.legacy;

import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.util.Collection;
import java.util.Locale;
import java.util.Objects;
import com.rss.identity.base.UserType;

/**
 * Instructs Spring MVC on how to parse and print elements of type 'UserType'. Starting
 * from Spring 3.0, Formatters have come as an improvement in comparison to legacy
 * PropertyEditors. See the following links for more details: - The Spring ref doc:
 * https://docs.spring.io/spring-framework/docs/current/spring-framework-reference/core.html#format
 */
@Component
public class UserTypeFormatter implements Formatter<UserType> {

	private final UserTypeRepository types;

	public UserTypeFormatter(UserTypeRepository types) {
		this.types = types;
	}

	@Override
	public String print(UserType userType, Locale locale) {
		String name = userType.getName();
		return (name != null) ? name : "<null>";
	}

	@Override
	public UserType parse(String text, Locale locale) throws ParseException {
		Collection<UserType> findUserTypes = this.types.findUserTypes();
		for (UserType type : findUserTypes) {
			if (Objects.equals(type.getName(), text)) {
				return type;
			}
		}
		throw new ParseException("type not found: " + text, 0);
	}

}
