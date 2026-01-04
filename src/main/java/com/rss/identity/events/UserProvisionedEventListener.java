/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Event listener for UserProvisionedEvent.
 * Handles user provisioning events and performs necessary actions.
 */
@Component
public class UserProvisionedEventListener {

	private static final Logger log = LoggerFactory.getLogger(UserProvisionedEventListener.class);

	/**
	 * Handles UserProvisionedEvent when a user is provisioned.
	 * @param event the UserProvisionedEvent containing user and tenant information
	 */
	@EventListener
	public void handle(UserProvisionedEvent event) {
		log.info("User provisioned for tenant {}", event.getTenantId());
		log.info("User ID: {}", event.getUserId());
		// TODO: Add additional processing logic here
		// For example: send notifications, update external systems, etc.
	}

}

