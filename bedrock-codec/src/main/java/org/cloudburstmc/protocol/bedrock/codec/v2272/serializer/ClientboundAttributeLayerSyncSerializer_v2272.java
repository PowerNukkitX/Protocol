package org.cloudburstmc.protocol.bedrock.codec.v2272.serializer;

import io.netty.buffer.ByteBuf;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.v2207.serializer.ClientboundAttributeLayerSyncSerializer_v2207;
import org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas.AtmosphereAttributeData;
import org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas.AttributeDataType;
import org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas.Color255RGB;
import org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas.CompositeAttributeOperation;
import org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas.EASAttributeData;
import org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas.LightingAttributeData;
import org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas.StringAttributeData;
import org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas.StringAttributeOperation;
import org.cloudburstmc.protocol.common.util.VarInts;

import java.util.Locale;

/**
 * Serializer for {@link org.cloudburstmc.protocol.bedrock.packet.ClientboundAttributeLayerSyncPacket} on v2272,
 * adding string, lighting, and atmosphere environment attribute variants.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ClientboundAttributeLayerSyncSerializer_v2272 extends ClientboundAttributeLayerSyncSerializer_v2207 {
    public static final ClientboundAttributeLayerSyncSerializer_v2272 INSTANCE = new ClientboundAttributeLayerSyncSerializer_v2272();

    @Override
    protected void writeAttributeData(ByteBuf buffer, BedrockCodecHelper helper, EASAttributeData data) {
        switch (data.getType()) {
            case STRING:
                VarInts.writeUnsignedInt(buffer, AttributeDataType.STRING.ordinal());
                this.writeStringAttributeData(buffer, helper, (StringAttributeData) data);
                break;
            case LIGHTING:
                VarInts.writeUnsignedInt(buffer, AttributeDataType.LIGHTING.ordinal());
                this.writeLightingAttributeData(buffer, helper, (LightingAttributeData) data);
                break;
            case ATMOSPHERE:
                VarInts.writeUnsignedInt(buffer, AttributeDataType.ATMOSPHERE.ordinal());
                this.writeAtmosphereAttributeData(buffer, helper, (AtmosphereAttributeData) data);
                break;
            default:
                super.writeAttributeData(buffer, helper, data);
                break;
        }
    }

    @Override
    protected EASAttributeData readAttributeData(ByteBuf buffer, BedrockCodecHelper helper) {
        final int readerIndex = buffer.readerIndex();
        final AttributeDataType type = AttributeDataType.from(VarInts.readUnsignedInt(buffer));
        switch (type) {
            case STRING:
                return this.readStringAttributeData(buffer, helper);
            case LIGHTING:
                return this.readLightingAttributeData(buffer, helper);
            case ATMOSPHERE:
                return this.readAtmosphereAttributeData(buffer, helper);
            default:
                buffer.readerIndex(readerIndex);
                return super.readAttributeData(buffer, helper);
        }
    }

    protected void writeStringAttributeData(ByteBuf buffer, BedrockCodecHelper helper, StringAttributeData data) {
        helper.writeString(buffer, data.getValue());
        final StringAttributeOperation operation = data.getOperation();
        helper.writeString(buffer, operation == null ? "override" : operation.name().toLowerCase(Locale.ROOT));
    }

    protected StringAttributeData readStringAttributeData(ByteBuf buffer, BedrockCodecHelper helper) {
        final StringAttributeData data = new StringAttributeData();
        data.setValue(helper.readString(buffer));
        data.setOperation(StringAttributeOperation.valueOf(helper.readString(buffer).toUpperCase(Locale.ROOT)));
        return data;
    }

    protected void writeLightingAttributeData(ByteBuf buffer, BedrockCodecHelper helper, LightingAttributeData data) {
        helper.writeOptionalNull(buffer, data.getSunIlluminance(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getSunColor(), this::writeColor255RGB);
        helper.writeOptionalNull(buffer, data.getMoonIlluminance(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getMoonColor(), this::writeColor255RGB);
        helper.writeOptionalNull(buffer, data.getOrbitalOffsetDegrees(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getFlashIlluminance(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getFlashColor(), this::writeColor255RGB);
        helper.writeOptionalNull(buffer, data.getEmissiveDesaturation(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getAmbientIlluminance(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getAmbientColor(), this::writeColor255RGB);
        helper.writeOptionalNull(buffer, data.getSkyIntensity(), ByteBuf::writeFloatLE);
        final CompositeAttributeOperation operation = data.getOperation();
        helper.writeString(buffer, (operation == null ? CompositeAttributeOperation.OVERRIDE : operation).getSerializeName());
    }

    protected LightingAttributeData readLightingAttributeData(ByteBuf buffer, BedrockCodecHelper helper) {
        final LightingAttributeData data = new LightingAttributeData();
        data.setSunIlluminance(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setSunColor(helper.readOptional(buffer, null, this::readColor255RGB));
        data.setMoonIlluminance(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setMoonColor(helper.readOptional(buffer, null, this::readColor255RGB));
        data.setOrbitalOffsetDegrees(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setFlashIlluminance(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setFlashColor(helper.readOptional(buffer, null, this::readColor255RGB));
        data.setEmissiveDesaturation(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setAmbientIlluminance(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setAmbientColor(helper.readOptional(buffer, null, this::readColor255RGB));
        data.setSkyIntensity(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setOperation(CompositeAttributeOperation.fromName(helper.readString(buffer)));
        return data;
    }

    protected void writeAtmosphereAttributeData(ByteBuf buffer, BedrockCodecHelper helper, AtmosphereAttributeData data) {
        helper.writeOptionalNull(buffer, data.getSkyZenithColor(), this::writeColor255RGB);
        helper.writeOptionalNull(buffer, data.getSkyHorizonColor(), this::writeColor255RGB);
        helper.writeOptionalNull(buffer, data.getHorizonBlendMin(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getHorizonBlendStart(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getHorizonBlendMieStart(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getHorizonBlendMax(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getRayleighStrength(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getSunMieStrength(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getMoonMieStrength(), ByteBuf::writeFloatLE);
        helper.writeOptionalNull(buffer, data.getSunGlareShape(), ByteBuf::writeFloatLE);
        final CompositeAttributeOperation operation = data.getOperation();
        helper.writeString(buffer, (operation == null ? CompositeAttributeOperation.OVERRIDE : operation).getSerializeName());
    }

    protected AtmosphereAttributeData readAtmosphereAttributeData(ByteBuf buffer, BedrockCodecHelper helper) {
        final AtmosphereAttributeData data = new AtmosphereAttributeData();
        data.setSkyZenithColor(helper.readOptional(buffer, null, this::readColor255RGB));
        data.setSkyHorizonColor(helper.readOptional(buffer, null, this::readColor255RGB));
        data.setHorizonBlendMin(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setHorizonBlendStart(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setHorizonBlendMieStart(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setHorizonBlendMax(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setRayleighStrength(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setSunMieStrength(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setMoonMieStrength(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setSunGlareShape(helper.readOptional(buffer, null, ByteBuf::readFloatLE));
        data.setOperation(CompositeAttributeOperation.fromName(helper.readString(buffer)));
        return data;
    }

    protected void writeColor255RGB(ByteBuf buffer, BedrockCodecHelper helper, Color255RGB color) {
        VarInts.writeUnsignedInt(buffer, color.getType());
        if (color.getType() == 0) {
            helper.writeString(buffer, color.getStringColor());
        } else {
            for (int i = 0; i < color.getArrayColor().length; i++) {
                buffer.writeIntLE(color.getArrayColor()[i]);
            }
        }
    }

    protected Color255RGB readColor255RGB(ByteBuf buffer, BedrockCodecHelper helper) {
        final Color255RGB color = new Color255RGB();
        color.setType(VarInts.readUnsignedInt(buffer));
        if (color.getType() == 0) {
            color.setStringColor(helper.readString(buffer));
        } else {
            for (int i = 0; i < color.getArrayColor().length; i++) {
                color.getArrayColor()[i] = buffer.readIntLE();
            }
        }
        return color;
    }
}
