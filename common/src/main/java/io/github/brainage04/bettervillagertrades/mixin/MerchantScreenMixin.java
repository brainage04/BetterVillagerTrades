package io.github.brainage04.bettervillagertrades.mixin;

import io.github.brainage04.bettervillagertrades.BetterVillagerTrades;
import io.github.brainage04.bettervillagertrades.BetterVillagerTradesCommands;
import io.github.brainage04.bettervillagertrades.TradeFilter;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.item.trading.MerchantOffers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MerchantScreen.class)
public abstract class MerchantScreenMixin extends AbstractContainerScreen<MerchantMenu> {
    @Shadow private int shopItem;

    private MerchantScreenMixin(
            final MerchantMenu menu, final Inventory inventory, final Component title) {
        super(menu, inventory, title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void init$tail(final CallbackInfo ci) {
        final ClientPacketListener connection = this.minecraft.getConnection();
        if (connection == null) {
            return;
        }
        final int controlsY = this.topPos + this.imageHeight + 4;
        if (BetterVillagerTradesCommands.isAvailable(
                connection.getCommands(), BetterVillagerTradesCommands.REROLL_PATH)) {
            this.addRenderableWidget(
                    Button.builder(
                                    Component.translatable("bettervillagertrades.button.reroll"),
                                    button ->
                                            this.bettervillagertrades$sendCommand(
                                                    String.join(
                                                            " ",
                                                            BetterVillagerTradesCommands
                                                                    .REROLL_PATH)))
                            .bounds(
                                    this.leftPos + BetterVillagerTrades.REROLL_BUTTON_X,
                                    controlsY,
                                    BetterVillagerTrades.CONTROL_BUTTON_WIDTH,
                                    BetterVillagerTrades.CONTROL_BUTTON_HEIGHT)
                            .build());
        }
        if (BetterVillagerTradesCommands.isAvailable(
                connection.getCommands(), BetterVillagerTradesCommands.FILTER_TOGGLE_PATH)) {
            this.addRenderableWidget(
                    Button.builder(
                                    Component.translatable("bettervillagertrades.button.filter"),
                                    button -> this.bettervillagertrades$toggleSelectedFilter())
                            .bounds(
                                    this.leftPos + BetterVillagerTrades.FILTER_BUTTON_X,
                                    controlsY,
                                    BetterVillagerTrades.CONTROL_BUTTON_WIDTH,
                                    BetterVillagerTrades.CONTROL_BUTTON_HEIGHT)
                            .build());
        }
    }

    @Unique
    private void bettervillagertrades$toggleSelectedFilter() {
        final MerchantOffers offers = this.menu.getOffers();
        if (this.shopItem < 0 || this.shopItem >= offers.size()) {
            return;
        }
        final TradeFilter filter = TradeFilter.fromStack(offers.get(this.shopItem).getResult());
        this.bettervillagertrades$sendCommand(
                String.join(" ", BetterVillagerTradesCommands.FILTER_TOGGLE_PATH)
                        + " "
                        + filter.commandArguments());
    }

    @Unique
    private void bettervillagertrades$sendCommand(final String command) {
        if (this.minecraft != null
                && minecraft.player != null
                && minecraft.player.connection != null) {
            minecraft.player.connection.sendCommand(command);
        }
    }
}
