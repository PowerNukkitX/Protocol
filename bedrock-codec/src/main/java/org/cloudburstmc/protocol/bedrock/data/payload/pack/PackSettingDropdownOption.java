package org.cloudburstmc.protocol.bedrock.data.payload.pack;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PackSettingDropdownOption {

    private String name;
    private String text;
}
