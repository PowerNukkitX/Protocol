package org.cloudburstmc.protocol.bedrock.data.payload.pack;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Static text label entry in a remote pack settings definition list.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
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
