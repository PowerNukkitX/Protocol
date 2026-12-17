package org.cloudburstmc.protocol.bedrock.data.payload.pack;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LabelPackSettingDefinition implements PackSettingDefinition {

    private String text;

    @Override
    public PackSettingDefinitionType getType() {
        return PackSettingDefinitionType.LABEL;
    }
}
