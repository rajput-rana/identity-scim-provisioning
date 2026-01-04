/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportRuntimeHints;

/**
 * Identity Provisioning Spring Boot Application.
 */
@SpringBootApplication
@ImportRuntimeHints(IdentityProvisioningRuntimeHints.class)
public class IdentityProvisioningApplication {

	public static void main(String[] args) {
		SpringApplication.run(IdentityProvisioningApplication.class, args);
	}

}
