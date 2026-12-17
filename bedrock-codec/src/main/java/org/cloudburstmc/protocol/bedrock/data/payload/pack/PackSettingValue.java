package org.cloudburstmc.protocol.bedrock.data.payload.pack;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.packet.ServerboundPackSettingChangePacket;

/**
 * Current value for a single remote pack setting.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PackSettingValue {

    private String name;
    private ServerboundPackSettingChangePacket.Type type;
    private Object value;
}
