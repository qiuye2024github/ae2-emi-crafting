package cn.qiuye.ae2ec;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(AE2EMIMod.MOD_ID)
public class AE2EMIMod {

    public static final String MOD_ID = "ae2ec";
    public static final String NAME = "AE2 EMI Crafting";
    public static final Logger LOGGER = LogManager.getLogger(NAME);

    public static ResourceLocation id(String name) {
        return new ResourceLocation(MOD_ID, name);
    }

    public AE2EMIMod() {
//        DistExecutor.unsafeRunForDist(() -> ClientProxy::new, () -> CommonProxy::new);
    }
}
