package org.cloudburstmc.protocol.bedrock.data.payload.pack;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
