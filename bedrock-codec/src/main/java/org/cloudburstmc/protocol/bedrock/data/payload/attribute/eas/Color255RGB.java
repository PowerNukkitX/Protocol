package org.cloudburstmc.protocol.bedrock.data.payload.attribute.eas;

import lombok.Data;

@Data
public class Color255RGB {

    private int type;
    private final int[] arrayColor = new int[3];
    private String stringColor;
}
