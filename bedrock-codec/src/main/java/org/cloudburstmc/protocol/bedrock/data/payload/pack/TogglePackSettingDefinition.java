package org.cloudburstmc.protocol.bedrock.data.payload.pack;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Boolean toggle entry in a remote pack settings definition list.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TogglePackSettingDefinition implements PackSettingDefinition {

    private String name;
    private String text;
    private boolean defaultValue;

    @Override
    public PackSettingDefinitionType getType() {
        return PackSettingDefinitionType.TOGGLE;
    }
}
