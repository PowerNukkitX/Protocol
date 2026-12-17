package org.cloudburstmc.protocol.bedrock.codec.v2272.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.v924.serializer.ClientboundTextureShiftSerializer_v924;
import org.cloudburstmc.protocol.bedrock.packet.ClientboundTextureShiftPacket;
import org.cloudburstmc.protocol.common.util.VarInts;

/**
 * Serializer for {@link ClientboundTextureShiftPacket} on v2272, without the step list field.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ClientboundTextureShiftSerializer_v2272 extends ClientboundTextureShiftSerializer_v924 {
    public static final ClientboundTextureShiftSerializer_v2272 INSTANCE = new ClientboundTextureShiftSerializer_v2272();

    @Override
    public void serialize(ByteBuf buffer, BedrockCodecHelper helper, ClientboundTextureShiftPacket packet) {
        buffer.writeByte(packet.getAction().ordinal());
        helper.writeString(buffer, packet.getCollectionName());
        helper.writeString(buffer, packet.getFromStep());
        helper.writeString(buffer, packet.getToStep());
        VarInts.writeUnsignedLong(buffer, packet.getCurrentLengthInTicks());
        VarInts.writeUnsignedLong(buffer, packet.getTotalLengthInTicks());
        buffer.writeBoolean(packet.isEnabled());
    }

    @Override
    public void deserialize(ByteBuf buffer, BedrockCodecHelper helper, ClientboundTextureShiftPacket packet) {
        packet.setAction(ClientboundTextureShiftPacket.Action.from(buffer.readUnsignedByte()));
        packet.setCollectionName(helper.readString(buffer));
        packet.setFromStep(helper.readString(buffer));
        packet.setToStep(helper.readString(buffer));
        packet.setCurrentLengthInTicks(VarInts.readUnsignedLong(buffer));
        packet.setTotalLengthInTicks(VarInts.readUnsignedLong(buffer));
        packet.setEnabled(buffer.readBoolean());
    }
}
