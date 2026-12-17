package org.cloudburstmc.protocol.bedrock.data.payload.pack;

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
