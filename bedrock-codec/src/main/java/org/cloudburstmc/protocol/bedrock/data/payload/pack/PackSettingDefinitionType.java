package org.cloudburstmc.protocol.bedrock.data.payload.pack;

/**
 * Discriminator for remote pack setting definition entries.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
public enum PackSettingDefinitionType {

    LABEL,
    SLIDER,
    TOGGLE,
    DROPDOWN,
    MULTISELECT;

    private static final PackSettingDefinitionType[] VALUES = values();

    public static PackSettingDefinitionType from(int ordinal) {
        if (ordinal >= 0 && ordinal < VALUES.length) {
            return VALUES[ordinal];
        }
        throw new UnsupportedOperationException("Detected unknown PackSettingDefinitionType ID: " + ordinal);
    }
}
