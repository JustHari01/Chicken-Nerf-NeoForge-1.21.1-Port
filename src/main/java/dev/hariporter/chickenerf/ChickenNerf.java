package dev.hariporter.chickenerf;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

@Mod(ChickenNerf.ID)
public final class ChickenNerf {
    public static final String ID="chicken_nerf";
    private static final ModConfigSpec SPEC;
    public static final ModConfigSpec.IntValue MIN_EGGS,MAX_EGGS;
    public static final ModConfigSpec.DoubleValue AVERAGE_HATCHING;
    static{
        var b=new ModConfigSpec.Builder();
        MIN_EGGS=b.comment("Minimum eggs produced by vanilla chicken breeding. Bounds are sorted.").defineInRange("minLaidEggs",1,0,10);
        MAX_EGGS=b.comment("Maximum eggs produced by vanilla chicken breeding. Bounds are sorted.").defineInRange("maxLaidEggs",3,0,10);
        AVERAGE_HATCHING=b.comment("Geometric mean before hard capping an impact to 256 hatchlings.").defineInRange("averageChickensFromEgg",.6,.01,100);
        SPEC=b.build();
    }
    public ChickenNerf(ModContainer c){c.registerConfig(ModConfig.Type.COMMON,SPEC);}
}
