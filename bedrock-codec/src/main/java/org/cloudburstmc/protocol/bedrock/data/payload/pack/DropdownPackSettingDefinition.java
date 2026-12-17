package org.cloudburstmc.protocol.bedrock.data.payload.pack;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Single select dropdown entry in a remote pack settings definition list.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DropdownPackSettingDefinition implements PackSettingDefinition {

    private String name;
    private String text;
    private List<PackSettingDropdownOption> options = new ObjectArrayList<>();
    private String defaultValue;

    @Override
    public PackSettingDefinitionType getType() {
        return PackSettingDefinitionType.DROPDOWN;
    }
}
