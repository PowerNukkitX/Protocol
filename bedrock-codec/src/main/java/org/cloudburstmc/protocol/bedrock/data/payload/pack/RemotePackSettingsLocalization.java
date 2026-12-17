package org.cloudburstmc.protocol.bedrock.data.payload.pack;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.LinkedHashMap;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RemotePackSettingsLocalization {

    private String locKey;
    private Map<String, String> localizedValues = new LinkedHashMap<>();
}
