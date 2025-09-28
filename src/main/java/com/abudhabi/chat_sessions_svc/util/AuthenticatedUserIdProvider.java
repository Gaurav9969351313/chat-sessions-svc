package com.abudhabi.chat_sessions_svc.util;

import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/**
 */
@Component
public class AuthenticatedUserIdProvider {
	
	/**
	 * Retrieves ID corresponding to the authenticated user from the security
	 * context.
	 * 
	 */
	public Long getUserId() {
		return Optional.ofNullable(SecurityContextHolder.getContext().getAuthentication())
		        .map(Authentication::getPrincipal)
		        .filter(Long.class::isInstance)
		        .map(Long.class::cast)
		        .orElseThrow(IllegalStateException::new);
	}
	
	/**
	 * Checks whether the security context is populated with a valid authentication
	 * object.
	 *
	 * @return {@code true} if an authentication context is available, {@code false}
	 *         otherwise.
	 */
	public boolean isAvailable() {
		final var authentication = SecurityContextHolder.getContext().getAuthentication();
		return Optional.ofNullable(authentication).isPresent();
	}

}