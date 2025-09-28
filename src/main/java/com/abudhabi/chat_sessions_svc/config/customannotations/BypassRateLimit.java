package com.abudhabi.chat_sessions_svc.config.customannotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation for excluding specific private API endpoints from rate limit
 * enforcement, allowing them to be accessed without restriction regardless of
 * the user's current rate limit plan.
 * 
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface BypassRateLimit {

}