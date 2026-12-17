package org.cloudburstmc.protocol.bedrock.codec.v2272.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.v2259.serializer.StartGameSerializer_v2259;
import org.cloudburstmc.protocol.bedrock.data.payload.configuration.ManagedChatConfiguration;

/**
 * Serializer for {@link org.cloudburstmc.protocol.bedrock.packet.StartGamePacket} on v2272,
 * encoding managed chat fields as optional booleans including global chat support.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class StartGameSerializer_v2272 extends StartGameSerializer_v2259 {
    public static final StartGameSerializer_v2272 INSTANCE = new StartGameSerializer_v2272();

    @Override
    protected void writeManagedChatConfiguration(ByteBuf buffer, BedrockCodecHelper helper, ManagedChatConfiguration configuration) {
        helper.writeOptionalNull(buffer, configuration.getEnabled(), ByteBuf::writeBoolean);
        helper.writeOptionalNull(buffer, configuration.getGlobalChatEnabled(), ByteBuf::writeBoolean);
    }

    @Override
    protected ManagedChatConfiguration readManagedChatConfiguration(ByteBuf buffer, BedrockCodecHelper helper) {
        final ManagedChatConfiguration configuration = new ManagedChatConfiguration();
        configuration.setEnabled(helper.readOptional(buffer, null, ByteBuf::readBoolean));
        configuration.setGlobalChatEnabled(helper.readOptional(buffer, null, ByteBuf::readBoolean));
        return configuration;
    }
}
