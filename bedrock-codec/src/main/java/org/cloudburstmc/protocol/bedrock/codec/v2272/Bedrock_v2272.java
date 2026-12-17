package org.cloudburstmc.protocol.bedrock.codec.v2272;

import org.cloudburstmc.protocol.bedrock.codec.BedrockCodec;
import org.cloudburstmc.protocol.bedrock.codec.v2259.Bedrock_v2259;
import org.cloudburstmc.protocol.bedrock.codec.v2272.serializer.ClientboundAttributeLayerSyncSerializer_v2272;
import org.cloudburstmc.protocol.bedrock.codec.v2272.serializer.ClientboundPackSettingsRemotePackCatalogSerializer_v2272;
import org.cloudburstmc.protocol.bedrock.codec.v2272.serializer.ClientboundPlayAudioContentSerializer_v2272;
import org.cloudburstmc.protocol.bedrock.codec.v2272.serializer.ClientboundShiftCollectionsSerializer_v2272;
import org.cloudburstmc.protocol.bedrock.codec.v2272.serializer.ClientboundTextureShiftSerializer_v2272;
import org.cloudburstmc.protocol.bedrock.codec.v2272.serializer.NetworkSettingsSerializer_v2272;
import org.cloudburstmc.protocol.bedrock.codec.v2272.serializer.StartGameSerializer_v2272;
import org.cloudburstmc.protocol.bedrock.data.PacketRecipient;
import org.cloudburstmc.protocol.bedrock.packet.ClientboundAttributeLayerSyncPacket;
import org.cloudburstmc.protocol.bedrock.packet.ClientboundPackSettingsRemotePackCatalogPacket;
import org.cloudburstmc.protocol.bedrock.packet.ClientboundPlayAudioContentPacket;
import org.cloudburstmc.protocol.bedrock.packet.ClientboundShiftCollectionsPacket;
import org.cloudburstmc.protocol.bedrock.packet.ClientboundTextureShiftPacket;
import org.cloudburstmc.protocol.bedrock.packet.MotionPredictionHintsPacket;
import org.cloudburstmc.protocol.bedrock.packet.NetworkSettingsPacket;
import org.cloudburstmc.protocol.bedrock.packet.StartGamePacket;

/**
 * Bedrock protocol codec for Minecraft Bedrock Edition 1.27.0 (protocol version 2272).
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
public class Bedrock_v2272 extends Bedrock_v2259 {

    public static final BedrockCodec CODEC = Bedrock_v2259.CODEC.toBuilder()
            .protocolVersion(2272)
            .minecraftVersion("1.27.0")
            .deregisterPacket(MotionPredictionHintsPacket.class)
            .updateSerializer(ClientboundAttributeLayerSyncPacket.class, ClientboundAttributeLayerSyncSerializer_v2272.INSTANCE)
            .updateSerializer(ClientboundPlayAudioContentPacket.class, ClientboundPlayAudioContentSerializer_v2272.INSTANCE)
            .updateSerializer(ClientboundTextureShiftPacket.class, ClientboundTextureShiftSerializer_v2272.INSTANCE)
            .updateSerializer(NetworkSettingsPacket.class, NetworkSettingsSerializer_v2272.INSTANCE)
            .updateSerializer(StartGamePacket.class, StartGameSerializer_v2272.INSTANCE)
            .registerPacket(ClientboundPackSettingsRemotePackCatalogPacket::new, ClientboundPackSettingsRemotePackCatalogSerializer_v2272.INSTANCE, 368, PacketRecipient.CLIENT)
            .registerPacket(ClientboundShiftCollectionsPacket::new, ClientboundShiftCollectionsSerializer_v2272.INSTANCE, 369, PacketRecipient.CLIENT)
            .build();
}
