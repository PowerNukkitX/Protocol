package org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas;

import lombok.Data;

/**
 * Lighting environment attribute payload containing optional lighting parameters and blend operation.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@Data
public class LightingAttributeData implements EASAttributeData {

    private Float sunIlluminance;
    private Color255RGB sunColor;
    private Float moonIlluminance;
    private Color255RGB moonColor;
    private Float orbitalOffsetDegrees;
    private Float flashIlluminance;
    private Color255RGB flashColor;
    private Float emissiveDesaturation;
    private Float ambientIlluminance;
    private Color255RGB ambientColor;
    private Float skyIntensity;
    private CompositeAttributeOperation operation = CompositeAttributeOperation.OVERRIDE;

    @Override
    public AttributeDataType getType() {
        return AttributeDataType.LIGHTING;
    }
}
