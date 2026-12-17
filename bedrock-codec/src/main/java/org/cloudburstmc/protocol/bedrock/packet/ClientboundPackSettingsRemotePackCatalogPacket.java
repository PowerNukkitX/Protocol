package org.cloudburstmc.protocol.bedrock.packet;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.cloudburstmc.protocol.bedrock.data.payload.pack.RemotePackSettingsPack;
import org.cloudburstmc.protocol.common.PacketSignal;

import java.util.List;

/**
 * Sent from the server to provide the catalog of server packs and their configurable settings.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@Data
@EqualsAndHashCode(doNotUseGetters = true)
@ToString(doNotUseGetters = true)
public class ClientboundPackSettingsRemotePackCatalogPacket implements BedrockPacket {

    private final List<RemotePackSettingsPack> packs = new ObjectArrayList<>();

    @Override
    public final PacketSignal handle(BedrockPacketHandler handler) {
        return handler.handle(this);
    }

    @Override
    public BedrockPacketType getPacketType() {
        return BedrockPacketType.CLIENTBOUND_PACK_SETTINGS_REMOTE_PACK_CATALOG;
    }

    @Override
    public ClientboundPackSettingsRemotePackCatalogPacket clone() {
        try {
            return (ClientboundPackSettingsRemotePackCatalogPacket) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
