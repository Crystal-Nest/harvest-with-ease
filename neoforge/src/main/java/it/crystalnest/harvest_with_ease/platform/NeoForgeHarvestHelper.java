package it.crystalnest.harvest_with_ease.platform;

import it.crystalnest.harvest_with_ease.platform.services.HarvestHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.state.BlockState;

/**
 * NeoForge harvest helper.
 */
public class NeoForgeHarvestHelper implements HarvestHelper {
  @Override
  public BlockSoundSet getSounds(ServerLevel level, ServerPlayer player, BlockState state, BlockPos pos) {
    return state.getSounds(level, pos, player);
  }

  @Override
  public boolean isHoe(ItemStack item) {
    return item.is(ItemTags.HOES);
  }
}
