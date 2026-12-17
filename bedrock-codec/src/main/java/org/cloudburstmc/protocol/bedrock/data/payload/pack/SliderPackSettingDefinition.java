package org.cloudburstmc.protocol.bedrock.data.payload.pack;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Numeric slider entry in a remote pack settings definition list.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SliderPackSettingDefinition implements PackSettingDefinition {

    private String name;
    private String text;
    private float min;
    private float max;
    private float step;
    private float defaultValue;

    @Override
    public PackSettingDefinitionType getType() {
        return PackSettingDefinitionType.SLIDER;
    }
}
