/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.administrator;

import org.junit.jupiter.api.Test;
import org.springframework.util.SerializationUtils;

import static org.assertj.core.api.Assertions.assertThat;

/**
 */
class AdministratorTests {

	@Test
	void testSerialization() {
		Administrator administrator = new Administrator();
		administrator.setFirstName("Zaphod");
		administrator.setLastName("Beeblebrox");
		administrator.setId(123);
		@SuppressWarnings("deprecation")
		Administrator other = (Administrator) SerializationUtils.deserialize(SerializationUtils.serialize(administrator));
		assertThat(other.getFirstName()).isEqualTo(administrator.getFirstName());
		assertThat(other.getLastName()).isEqualTo(administrator.getLastName());
		assertThat(other.getId()).isEqualTo(administrator.getId());
	}

}
