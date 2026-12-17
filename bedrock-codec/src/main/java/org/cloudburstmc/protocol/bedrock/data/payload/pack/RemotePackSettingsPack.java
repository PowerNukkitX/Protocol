package org.cloudburstmc.protocol.bedrock.data.payload.pack;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

/**
 * Describes a server pack with configurable settings in the remote pack settings catalog.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RemotePackSettingsPack {

    private UUID packId;
    private String packVersion;
    private String contentId;
    private String name;
    private String description;
    private boolean marketplaceItem;
    private boolean platformLocked;
    private boolean addon;
    private List<PackSettingDefinition> settingsDefinitions = new ObjectArrayList<>();
    private List<PackSettingValue> settingsValues = new ObjectArrayList<>();
    private List<RemotePackSettingsLocalization> localizationKeys = new ObjectArrayList<>();
}
