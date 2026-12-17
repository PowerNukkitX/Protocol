package org.cloudburstmc.protocol.bedrock.data.payload;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Defines a texture shift collection and its allowed step names.
 *
 * @author xRookieFight
 * @since 3.0.0.Beta8-SNAPSHOT
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShiftCollection {

    private String collectionName;
    private List<String> steps = new ObjectArrayList<>();
}
