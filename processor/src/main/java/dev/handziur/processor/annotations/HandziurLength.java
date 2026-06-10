package dev.handziur.processor.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface HandziurLength {
    int min() default 0;
    int max() default 255;
    String message() default "Invalid length boundary";
}
