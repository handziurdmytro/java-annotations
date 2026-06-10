package dev.handziur.app;

import dev.handziur.processor.annotations.HandziurLength;
import dev.handziur.processor.annotations.HandziurNotNull;

import java.lang.reflect.Field;

public class HandziurRuntimeValidator {

    public static void validateState(Object target) throws Exception {
        Class<?> aClass = target.getClass();

        for (Field field : aClass.getDeclaredFields()) {
            field.setAccessible(true);
            Object value = field.get(target);

            HandziurNotNull notNullNode = field.getAnnotation(HandziurNotNull.class);
            if (notNullNode != null && value == null) {
                throw new RuntimeException("Validation failed for field '" + field.getName() + "': " + notNullNode.message());
            }

            HandziurLength lengthNode = field.getAnnotation(HandziurLength.class);
            if (lengthNode != null && value != null && value instanceof String) {
                String strValue = (String) value;
                if (strValue.length() < lengthNode.min() || strValue.length() > lengthNode.max()) {
                    throw new RuntimeException("Validation failed for field '" + field.getName() + "': " + lengthNode.message());
                }
            }
        }
    }
}
