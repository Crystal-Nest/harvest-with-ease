package it.crystalnest.harvest_with_ease;

import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig.Type;
import it.crystalnest.harvest_with_ease.config.ModConfig;
import it.crystalnest.harvest_with_ease.handler.HandlerRegistry;
import net.fabricmc.api.ModInitializer;
import org.jetbrains.annotations.ApiStatus;

/**
 * Mod loader.
 */
@ApiStatus.Internal
public class ModLoader implements ModInitializer {
  @Override
  public void onInitialize() {
    ConfigRegistry.INSTANCE.register(Constants.MOD_ID, Type.LOCAL, ModConfig.SPEC, ModConfig.FILE_NAME);
    CommonModLoader.init();
    HandlerRegistry.register();
  }
}
