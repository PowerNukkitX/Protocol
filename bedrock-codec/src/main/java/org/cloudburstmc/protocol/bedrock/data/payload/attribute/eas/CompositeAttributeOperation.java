package org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Locale;

/**
 * Blending operation for composite environment attributes such as lighting and atmosphere.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@Getter
@RequiredArgsConstructor
public enum CompositeAttributeOperation {

    OVERRIDE("override"),
    ALPHA_BLEND("alpha_blend");

    private static final CompositeAttributeOperation[] VALUES = values();

    private final String serializeName;

    public static CompositeAttributeOperation from(int ordinal) {
        if (ordinal >= 0 && ordinal < VALUES.length) {
            return VALUES[ordinal];
        }
        throw new UnsupportedOperationException("Detected unknown CompositeAttributeOperation ID: " + ordinal);
    }

    public static CompositeAttributeOperation fromName(String name) {
        final String normalized = name.toLowerCase(Locale.ROOT);
        for (CompositeAttributeOperation value : VALUES) {
            if (value.serializeName.equals(normalized)) {
                return value;
            }
        }
        throw new UnsupportedOperationException("Detected unknown CompositeAttributeOperation name: " + name);
    }
}
