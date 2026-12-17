package org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas;

import lombok.Data;

/**
 * RGB color value for environment attributes, encoded either as a hex string or a three element int array.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@Data
public class Color255RGB {

    private int type;
    private final int[] arrayColor = new int[3];
    private String stringColor;
}
