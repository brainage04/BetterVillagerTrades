package io.github.brainage04.bettervillagertrades.mixin;

import io.github.brainage04.bettervillagertrades.BetterVillagerTrades;
import io.github.brainage04.bettervillagertrades.IVillagerTradeReroller;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.npc.villager.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Villager.class)
public abstract class VillagerMixin implements IVillagerTradeReroller {
    @Shadow
    protected abstract void updateTrades(ServerLevel level);

    @Unique private int bettervillagertrades$offerCountBeforeUpdate;

    @Inject(method = "updateTrades", at = @At("HEAD"))
    private void betterVillagerTrades$captureOfferCount(
            final ServerLevel level, final CallbackInfo ci) {
        this.bettervillagertrades$offerCountBeforeUpdate =
                ((Villager) (Object) this).getOffers().size();
    }

    @Inject(method = "updateTrades", at = @At("TAIL"))
    private void betterVillagerTrades$maximizeNewOffers(
            final ServerLevel level, final CallbackInfo ci) {
        BetterVillagerTrades.maximizeNewVillagerOffers(
                (Villager) (Object) this, level, this.bettervillagertrades$offerCountBeforeUpdate);
    }

    @Override
    public void betterVillagerTrades$rerollTrades(final ServerLevel level) {
        ((Villager) (Object) this).getOffers().clear();
        this.updateTrades(level);
    }
}
