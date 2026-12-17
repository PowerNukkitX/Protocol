package org.cloudburstmc.protocol.bedrock.codec.v2272.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.BedrockPacketSerializer;
import org.cloudburstmc.protocol.bedrock.data.payload.ShiftCollection;
import org.cloudburstmc.protocol.bedrock.packet.ClientboundShiftCollectionsPacket;

/**
 * Serializer for {@link ClientboundShiftCollectionsPacket} on v2272.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ClientboundShiftCollectionsSerializer_v2272 implements BedrockPacketSerializer<ClientboundShiftCollectionsPacket> {
    public static final ClientboundShiftCollectionsSerializer_v2272 INSTANCE = new ClientboundShiftCollectionsSerializer_v2272();

    @Override
    public void serialize(ByteBuf buffer, BedrockCodecHelper helper, ClientboundShiftCollectionsPacket packet) {
        helper.writeArray(buffer, packet.getCollections(), this::writeCollection);
    }

    @Override
    public void deserialize(ByteBuf buffer, BedrockCodecHelper helper, ClientboundShiftCollectionsPacket packet) {
        helper.readArray(buffer, packet.getCollections(), this::readCollection);
    }

    protected void writeCollection(ByteBuf buffer, BedrockCodecHelper helper, ShiftCollection collection) {
        helper.writeString(buffer, collection.getCollectionName());
        helper.writeArray(buffer, collection.getSteps(), helper::writeString);
    }

    protected ShiftCollection readCollection(ByteBuf buffer, BedrockCodecHelper helper) {
        final ShiftCollection collection = new ShiftCollection();
        collection.setCollectionName(helper.readString(buffer));
        helper.readArray(buffer, collection.getSteps(), helper::readString);
        return collection;
    }
}
