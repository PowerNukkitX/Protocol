package org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas;

import lombok.Data;

/**
 * Atmosphere environment attribute payload containing optional sky and scattering parameters and blend operation.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@Data
public class AtmosphereAttributeData implements EASAttributeData {

    private Color255RGB skyZenithColor;
    private Color255RGB skyHorizonColor;
    private Float horizonBlendMin;
    private Float horizonBlendStart;
    private Float horizonBlendMieStart;
    private Float horizonBlendMax;
    private Float rayleighStrength;
    private Float sunMieStrength;
    private Float moonMieStrength;
    private Float sunGlareShape;
    private CompositeAttributeOperation operation = CompositeAttributeOperation.OVERRIDE;

    @Override
    public AttributeDataType getType() {
        return AttributeDataType.ATMOSPHERE;
    }
}
