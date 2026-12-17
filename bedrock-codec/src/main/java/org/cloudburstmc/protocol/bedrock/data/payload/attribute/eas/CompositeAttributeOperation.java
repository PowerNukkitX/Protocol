package org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Locale;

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
