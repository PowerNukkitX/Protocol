package org.cloudburstmc.protocol.bedrock.codec.v2272.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.v2259.serializer.NetworkSettingsSerializer_v2259;
import org.cloudburstmc.protocol.bedrock.data.PacketCompressionAlgorithm;
import org.cloudburstmc.protocol.bedrock.data.SctpRecoveryProfile;
import org.cloudburstmc.protocol.bedrock.packet.NetworkSettingsPacket;

/**
 * Serializer for {@link NetworkSettingsPacket} on v2272, mapping Zstd to wire ID 2 and None to 0xFFFF.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class NetworkSettingsSerializer_v2272 extends NetworkSettingsSerializer_v2259 {
    public static final NetworkSettingsSerializer_v2272 INSTANCE = new NetworkSettingsSerializer_v2272();

    @Override
    public void serialize(ByteBuf buffer, BedrockCodecHelper helper, NetworkSettingsPacket packet) {
        buffer.writeShortLE(packet.getCompressionThreshold());
        buffer.writeShortLE(this.toCompressionAlgorithmId(packet.getCompressionAlgorithm()));
        buffer.writeBoolean(packet.isClientThrottleEnabled());
        buffer.writeByte(packet.getClientThrottleThreshold());
        buffer.writeFloatLE(packet.getClientThrottleScalar());
        buffer.writeByte(packet.getSctpRecoveryProfile().ordinal());
    }

    @Override
    public void deserialize(ByteBuf buffer, BedrockCodecHelper helper, NetworkSettingsPacket packet) {
        packet.setCompressionThreshold(buffer.readUnsignedShortLE());
        packet.setCompressionAlgorithm(this.fromCompressionAlgorithmId(buffer.readUnsignedShortLE()));
        packet.setClientThrottleEnabled(buffer.readBoolean());
        packet.setClientThrottleThreshold(buffer.readUnsignedByte());
        packet.setClientThrottleScalar(buffer.readFloatLE());
        packet.setSctpRecoveryProfile(SctpRecoveryProfile.from(buffer.readUnsignedByte()));
    }

    protected int toCompressionAlgorithmId(PacketCompressionAlgorithm algorithm) {
        switch (algorithm) {
            case ZLIB:
                return 0;
            case SNAPPY:
                return 1;
            case ZSTD:
                return 2;
            case NONE:
                return 0xFFFF;
            default:
                throw new IllegalArgumentException("Unknown compression algorithm: " + algorithm);
        }
    }

    protected PacketCompressionAlgorithm fromCompressionAlgorithmId(int id) {
        switch (id) {
            case 0:
                return PacketCompressionAlgorithm.ZLIB;
            case 1:
                return PacketCompressionAlgorithm.SNAPPY;
            case 2:
                return PacketCompressionAlgorithm.ZSTD;
            case 0xFF:
            case 0xFFFF:
                return PacketCompressionAlgorithm.NONE;
            default:
                throw new IllegalArgumentException("Unknown compression algorithm ID: " + id);
        }
    }
}
