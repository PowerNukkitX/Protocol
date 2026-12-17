package org.cloudburstmc.protocol.bedrock.codec.v2272.serializer;

import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.cloudburstmc.protocol.bedrock.codec.BedrockCodecHelper;
import org.cloudburstmc.protocol.bedrock.codec.BedrockPacketSerializer;
import org.cloudburstmc.protocol.bedrock.data.payload.pack.DropdownPackSettingDefinition;
import org.cloudburstmc.protocol.bedrock.data.payload.pack.LabelPackSettingDefinition;
import org.cloudburstmc.protocol.bedrock.data.payload.pack.MultiSelectPackSettingDefinition;
import org.cloudburstmc.protocol.bedrock.data.payload.pack.PackSettingDefinition;
import org.cloudburstmc.protocol.bedrock.data.payload.pack.PackSettingDefinitionType;
import org.cloudburstmc.protocol.bedrock.data.payload.pack.PackSettingDropdownOption;
import org.cloudburstmc.protocol.bedrock.data.payload.pack.PackSettingValue;
import org.cloudburstmc.protocol.bedrock.data.payload.pack.RemotePackSettingsLocalization;
import org.cloudburstmc.protocol.bedrock.data.payload.pack.RemotePackSettingsPack;
import org.cloudburstmc.protocol.bedrock.data.payload.pack.SliderPackSettingDefinition;
import org.cloudburstmc.protocol.bedrock.data.payload.pack.TogglePackSettingDefinition;
import org.cloudburstmc.protocol.bedrock.packet.ClientboundPackSettingsRemotePackCatalogPacket;
import org.cloudburstmc.protocol.bedrock.packet.ServerboundPackSettingChangePacket;
import org.cloudburstmc.protocol.common.util.VarInts;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Serializer for {@link ClientboundPackSettingsRemotePackCatalogPacket} on v2272.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ClientboundPackSettingsRemotePackCatalogSerializer_v2272 implements BedrockPacketSerializer<ClientboundPackSettingsRemotePackCatalogPacket> {
    public static final ClientboundPackSettingsRemotePackCatalogSerializer_v2272 INSTANCE = new ClientboundPackSettingsRemotePackCatalogSerializer_v2272();

    @Override
    public void serialize(ByteBuf buffer, BedrockCodecHelper helper, ClientboundPackSettingsRemotePackCatalogPacket packet) {
        helper.writeArray(buffer, packet.getPacks(), this::writePack);
    }

    @Override
    public void deserialize(ByteBuf buffer, BedrockCodecHelper helper, ClientboundPackSettingsRemotePackCatalogPacket packet) {
        helper.readArray(buffer, packet.getPacks(), this::readPack);
    }

    protected void writePack(ByteBuf buffer, BedrockCodecHelper helper, RemotePackSettingsPack pack) {
        helper.writeUuid(buffer, pack.getPackId());
        helper.writeString(buffer, pack.getPackVersion());
        helper.writeString(buffer, pack.getContentId());
        helper.writeString(buffer, pack.getName());
        helper.writeString(buffer, pack.getDescription());
        buffer.writeBoolean(pack.isMarketplaceItem());
        buffer.writeBoolean(pack.isPlatformLocked());
        buffer.writeBoolean(pack.isAddon());
        helper.writeArray(buffer, pack.getSettingsDefinitions(), this::writeSettingDefinition);
        helper.writeArray(buffer, pack.getSettingsValues(), this::writeSettingValue);
        helper.writeArray(buffer, pack.getLocalizationKeys(), this::writeLocalization);
    }

    protected RemotePackSettingsPack readPack(ByteBuf buffer, BedrockCodecHelper helper) {
        final RemotePackSettingsPack pack = new RemotePackSettingsPack();
        pack.setPackId(helper.readUuid(buffer));
        pack.setPackVersion(helper.readString(buffer));
        pack.setContentId(helper.readStringMaxLen(buffer, 256));
        pack.setName(helper.readStringMaxLen(buffer, 256));
        pack.setDescription(helper.readStringMaxLen(buffer, 1024));
        pack.setMarketplaceItem(buffer.readBoolean());
        pack.setPlatformLocked(buffer.readBoolean());
        pack.setAddon(buffer.readBoolean());
        helper.readArray(buffer, pack.getSettingsDefinitions(), this::readSettingDefinition);
        helper.readArray(buffer, pack.getSettingsValues(), this::readSettingValue);
        helper.readArray(buffer, pack.getLocalizationKeys(), this::readLocalization);
        return pack;
    }

    protected void writeSettingDefinition(ByteBuf buffer, BedrockCodecHelper helper, PackSettingDefinition definition) {
        buffer.writeByte(definition.getType().ordinal());
        switch (definition.getType()) {
            case LABEL: {
                final LabelPackSettingDefinition label = (LabelPackSettingDefinition) definition;
                helper.writeString(buffer, label.getText());
                break;
            }
            case SLIDER: {
                final SliderPackSettingDefinition slider = (SliderPackSettingDefinition) definition;
                helper.writeString(buffer, slider.getName());
                helper.writeString(buffer, slider.getText());
                buffer.writeFloatLE(slider.getMin());
                buffer.writeFloatLE(slider.getMax());
                buffer.writeFloatLE(slider.getStep());
                buffer.writeFloatLE(slider.getDefaultValue());
                break;
            }
            case TOGGLE: {
                final TogglePackSettingDefinition toggle = (TogglePackSettingDefinition) definition;
                helper.writeString(buffer, toggle.getName());
                helper.writeString(buffer, toggle.getText());
                buffer.writeBoolean(toggle.isDefaultValue());
                break;
            }
            case DROPDOWN: {
                final DropdownPackSettingDefinition dropdown = (DropdownPackSettingDefinition) definition;
                helper.writeString(buffer, dropdown.getName());
                helper.writeString(buffer, dropdown.getText());
                helper.writeArray(buffer, dropdown.getOptions(), this::writeDropdownOption);
                helper.writeString(buffer, dropdown.getDefaultValue());
                break;
            }
            case MULTISELECT: {
                final MultiSelectPackSettingDefinition multiSelect = (MultiSelectPackSettingDefinition) definition;
                helper.writeString(buffer, multiSelect.getName());
                helper.writeString(buffer, multiSelect.getText());
                helper.writeArray(buffer, multiSelect.getOptions(), this::writeDropdownOption);
                helper.writeArray(buffer, multiSelect.getDefaults(), helper::writeString);
                helper.writeString(buffer, multiSelect.getSelectionText());
                break;
            }
        }
    }

    protected PackSettingDefinition readSettingDefinition(ByteBuf buffer, BedrockCodecHelper helper) {
        final PackSettingDefinitionType type = PackSettingDefinitionType.from(buffer.readUnsignedByte());
        switch (type) {
            case LABEL:
                return new LabelPackSettingDefinition(helper.readString(buffer));
            case SLIDER:
                return new SliderPackSettingDefinition(
                        helper.readString(buffer),
                        helper.readString(buffer),
                        buffer.readFloatLE(),
                        buffer.readFloatLE(),
                        buffer.readFloatLE(),
                        buffer.readFloatLE()
                );
            case TOGGLE:
                return new TogglePackSettingDefinition(
                        helper.readString(buffer),
                        helper.readString(buffer),
                        buffer.readBoolean()
                );
            case DROPDOWN: {
                final DropdownPackSettingDefinition dropdown = new DropdownPackSettingDefinition();
                dropdown.setName(helper.readString(buffer));
                dropdown.setText(helper.readString(buffer));
                helper.readArray(buffer, dropdown.getOptions(), this::readDropdownOption);
                dropdown.setDefaultValue(helper.readString(buffer));
                return dropdown;
            }
            case MULTISELECT: {
                final MultiSelectPackSettingDefinition multiSelect = new MultiSelectPackSettingDefinition();
                multiSelect.setName(helper.readString(buffer));
                multiSelect.setText(helper.readString(buffer));
                helper.readArray(buffer, multiSelect.getOptions(), this::readDropdownOption);
                helper.readArray(buffer, multiSelect.getDefaults(), helper::readString);
                multiSelect.setSelectionText(helper.readString(buffer));
                return multiSelect;
            }
            default:
                throw new IllegalStateException("Read unknown PackSettingDefinitionType: " + type);
        }
    }

    protected void writeDropdownOption(ByteBuf buffer, BedrockCodecHelper helper, PackSettingDropdownOption option) {
        helper.writeString(buffer, option.getName());
        helper.writeString(buffer, option.getText());
    }

    protected PackSettingDropdownOption readDropdownOption(ByteBuf buffer, BedrockCodecHelper helper) {
        return new PackSettingDropdownOption(helper.readString(buffer), helper.readString(buffer));
    }

    @SuppressWarnings("unchecked")
    protected void writeSettingValue(ByteBuf buffer, BedrockCodecHelper helper, PackSettingValue setting) {
        helper.writeString(buffer, setting.getName());
        VarInts.writeUnsignedInt(buffer, setting.getType().ordinal());
        final Object value = setting.getValue();
        switch (setting.getType()) {
            case FLOAT:
                buffer.writeFloatLE((float) value);
                break;
            case BOOLEAN:
                buffer.writeBoolean((boolean) value);
                break;
            case STRING:
                helper.writeString(buffer, (String) value);
                break;
            case ARRAY:
                helper.writeArray(buffer, (List<String>) value, helper::writeString);
                break;
        }
    }

    protected PackSettingValue readSettingValue(ByteBuf buffer, BedrockCodecHelper helper) {
        final String name = helper.readString(buffer);
        final ServerboundPackSettingChangePacket.Type type = ServerboundPackSettingChangePacket.Type.from(VarInts.readUnsignedInt(buffer));
        final Object value;
        switch (type) {
            case FLOAT:
                value = buffer.readFloatLE();
                break;
            case BOOLEAN:
                value = buffer.readBoolean();
                break;
            case STRING:
                value = helper.readString(buffer);
                break;
            case ARRAY: {
                final List<String> list = new ObjectArrayList<>();
                helper.readArray(buffer, list, helper::readString);
                value = list;
                break;
            }
            default:
                throw new IllegalStateException("Read unknown PackSettingValue type: " + type);
        }
        return new PackSettingValue(name, type, value);
    }

    protected void writeLocalization(ByteBuf buffer, BedrockCodecHelper helper, RemotePackSettingsLocalization localization) {
        helper.writeString(buffer, localization.getLocKey());
        final Map<String, String> values = localization.getLocalizedValues();
        VarInts.writeUnsignedInt(buffer, values.size());
        for (Map.Entry<String, String> entry : values.entrySet()) {
            helper.writeString(buffer, entry.getKey());
            helper.writeString(buffer, entry.getValue());
        }
    }

    protected RemotePackSettingsLocalization readLocalization(ByteBuf buffer, BedrockCodecHelper helper) {
        final String locKey = helper.readString(buffer);
        final int count = VarInts.readUnsignedInt(buffer);
        final Map<String, String> values = new LinkedHashMap<>(count);
        for (int i = 0; i < count; i++) {
            final String locale = helper.readString(buffer);
            values.put(locale, helper.readString(buffer));
        }
        return new RemotePackSettingsLocalization(locKey, values);
    }
}
