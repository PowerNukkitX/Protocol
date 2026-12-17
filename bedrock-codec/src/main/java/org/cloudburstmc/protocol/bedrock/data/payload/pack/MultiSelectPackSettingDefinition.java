package org.cloudburstmc.protocol.bedrock.data.payload.pack;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MultiSelectPackSettingDefinition implements PackSettingDefinition {

    private String name;
    private String text;
    private List<PackSettingDropdownOption> options = new ObjectArrayList<>();
    private List<String> defaults = new ObjectArrayList<>();
    private String selectionText = "";

    @Override
    public PackSettingDefinitionType getType() {
        return PackSettingDefinitionType.MULTISELECT;
    }
}
