package com.erix.creatorsword.config;

import net.createmod.catnip.config.ConfigBase;
import org.jetbrains.annotations.NotNull;

public class CSServer extends ConfigBase {
    public final CaptureBoxCfg captureBox =
            nested(0, CaptureBoxCfg::new, "Capture Box interaction and crushing loot settings.");

    public final FrogportGrappleCfg frogportGrapple =
            nested(0, FrogportGrappleCfg::new, Comments.frogport_rules);

    public final FlywheelMaceCfg flywheelMace =
            nested(0, FlywheelMaceCfg::new, "Flywheel Mace charge and dash settings.");

    public final SwordPedestalCfg swordPedestal =
            nested(0, SwordPedestalCfg::new, "Stress capacity shared by regular and brass sword pedestals.");

    @Override
    public @NotNull String getName() {
        return "server";
    }

    private static class Comments {
        static String frogport_rules =
                """
                Frogport Grapple Capture Rules
                - ruleMode = DEFAULT: use built-in defaults
                - ruleMode = CUSTOM : read selectors from config lists (level0-3, deny)
                
                Selector syntax:
                  - category:<MobCategory>   e.g. category:MONSTER
                  - #<tag>                  e.g. #minecraft:bosses
                  - entity:<id>             e.g. entity:minecraft:zombie
                
                Empty [] level list means OTHERS at that level, but Deny always overrides.
                """;
    }
}
