package org.openmarkov.learning.algorithm.scoreAndSearch.metric.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation definition for Metric class
 * @author Inigo
 *
 */
@Retention(RetentionPolicy.RUNTIME)
@Target (ElementType.TYPE)
public @interface MetricType
{
    String name();
}
