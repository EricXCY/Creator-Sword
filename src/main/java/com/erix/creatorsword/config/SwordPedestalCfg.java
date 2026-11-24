package com.erix.creatorsword.config;

import net.createmod.catnip.config.ConfigBase;
import org.jetbrains.annotations.NotNull;

public class SwordPedestalCfg extends ConfigBase {
    public final ConfigInt lowest = i(4096, 0, "lowest",
            "Total stress capacity in SU for sword_pedestal/lowest items.");
    public final ConfigInt low = i(8192, 0, "low",
            "Total stress capacity in SU for sword_pedestal/low items.");
    public final ConfigInt medium = i(16384, 0, "medium",
            "Total stress capacity in SU for sword_pedestal/medium items.");
    public final ConfigInt high = i(32768, 0, "high",
            "Total stress capacity in SU for sword_pedestal/high items.");
    public final ConfigInt highest = i(65536, 0, "highest",
            "Total stress capacity in SU for sword_pedestal/highest items.");

    @Override
    public @NotNull String getName() {
        return "swordPedestal";
    }
}