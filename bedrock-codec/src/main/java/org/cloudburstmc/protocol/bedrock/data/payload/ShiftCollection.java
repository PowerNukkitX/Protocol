package org.cloudburstmc.protocol.bedrock.data.payload;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShiftCollection {

    private String collectionName;
    private List<String> steps = new ObjectArrayList<>();
}
