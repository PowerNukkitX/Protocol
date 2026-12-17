package org.cloudburstmc.protocol.bedrock.packet;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.cloudburstmc.protocol.bedrock.data.payload.ShiftCollection;
import org.cloudburstmc.protocol.common.PacketSignal;

import java.util.List;

/**
 * Defines authoritative texture shift collections and their allowed steps before initialization.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@Data
@EqualsAndHashCode(doNotUseGetters = true)
@ToString(doNotUseGetters = true)
public class ClientboundShiftCollectionsPacket implements BedrockPacket {

    private final List<ShiftCollection> collections = new ObjectArrayList<>();

    @Override
    public final PacketSignal handle(BedrockPacketHandler handler) {
        return handler.handle(this);
    }

    @Override
    public BedrockPacketType getPacketType() {
        return BedrockPacketType.CLIENTBOUND_SHIFT_COLLECTIONS;
    }

    @Override
    public ClientboundShiftCollectionsPacket clone() {
        try {
            return (ClientboundShiftCollectionsPacket) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
