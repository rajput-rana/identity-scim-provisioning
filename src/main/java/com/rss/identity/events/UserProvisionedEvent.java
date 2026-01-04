/**
 * @author Rana Shaminder Singh
 */

package com.rss.identity.events;

import org.springframework.context.ApplicationEvent;

/**
 * Domain event published when a user is provisioned.
 * This event is fired after a user is successfully created in the system.
 */
public class UserProvisionedEvent extends ApplicationEvent {

	private final Long userId;

	private final String tenantId;

	public UserProvisionedEvent(Object source, Long userId, String tenantId) {
		super(source);
		this.userId = userId;
		this.tenantId = tenantId;
	}

	public Long getUserId() {
		return userId;
	}

	public String getTenantId() {
		return tenantId;
	}

}

