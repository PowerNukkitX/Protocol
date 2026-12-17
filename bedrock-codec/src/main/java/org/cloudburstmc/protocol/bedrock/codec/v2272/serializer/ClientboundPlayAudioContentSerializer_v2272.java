package org.cloudburstmc.protocol.bedrock.codec.v2272.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.v2259.serializer.ClientboundPlayAudioContentSerializer_v2259;
import org.cloudburstmc.protocol.bedrock.packet.ClientboundPlayAudioContentPacket;

/**
 * Serializer for {@link ClientboundPlayAudioContentPacket} on v2272, adding trailing fade out seconds.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ClientboundPlayAudioContentSerializer_v2272 extends ClientboundPlayAudioContentSerializer_v2259 {
    public static final ClientboundPlayAudioContentSerializer_v2272 INSTANCE = new ClientboundPlayAudioContentSerializer_v2272();

    @Override
    public void serialize(ByteBuf buffer, BedrockCodecHelper helper, ClientboundPlayAudioContentPacket packet) {
        super.serialize(buffer, helper, packet);
        buffer.writeFloatLE(packet.getFadeOutSeconds());
    }

    @Override
    public void deserialize(ByteBuf buffer, BedrockCodecHelper helper, ClientboundPlayAudioContentPacket packet) {
        super.deserialize(buffer, helper, packet);
        packet.setFadeOutSeconds(buffer.readFloatLE());
    }
}
