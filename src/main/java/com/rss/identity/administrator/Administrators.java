/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.administrator;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * Simple domain object representing a list of administrators. Mostly here to be used for
 * the 'administrators' {@link org.springframework.web.servlet.view.xml.MarshallingView}.
 *
 */
@XmlRootElement
public class Administrators {

	private List<Administrator> administrators;

	@XmlElement
	public List<Administrator> getAdministratorList() {
		if (administrators == null) {
			administrators = new ArrayList<>();
		}
		return administrators;
	}

}
