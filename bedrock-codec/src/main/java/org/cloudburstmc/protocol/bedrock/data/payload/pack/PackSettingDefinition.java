package org.cloudburstmc.protocol.bedrock.data.payload.pack;

/**
 * Base contract for pack setting UI definitions sent in the remote pack settings catalog.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
public interface PackSettingDefinition {

    PackSettingDefinitionType getType();
}
