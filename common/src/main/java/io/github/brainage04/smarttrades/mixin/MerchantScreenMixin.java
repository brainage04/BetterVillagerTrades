package io.github.brainage04.smarttrades.mixin;

import io.github.brainage04.smarttrades.SmartTrades;
import io.github.brainage04.smarttrades.SmartTradesCommands;
import io.github.brainage04.smarttrades.TradeFilter;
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
        if (SmartTradesCommands.isAvailable(
                connection.getCommands(), SmartTradesCommands.REROLL_PATH)) {
            this.addRenderableWidget(
                    Button.builder(
                                    Component.translatable("smarttrades.button.reroll"),
                                    button ->
                                            this.smarttrades$sendCommand(
                                                    String.join(
                                                            " ", SmartTradesCommands.REROLL_PATH)))
                            .bounds(
                                    this.leftPos + SmartTrades.REROLL_BUTTON_X,
                                    controlsY,
                                    SmartTrades.CONTROL_BUTTON_WIDTH,
                                    SmartTrades.CONTROL_BUTTON_HEIGHT)
                            .build());
        }
        if (SmartTradesCommands.isAvailable(
                connection.getCommands(), SmartTradesCommands.FILTER_TOGGLE_PATH)) {
            this.addRenderableWidget(
                    Button.builder(
                                    Component.translatable("smarttrades.button.filter"),
                                    button -> this.smarttrades$toggleSelectedFilter())
                            .bounds(
                                    this.leftPos + SmartTrades.FILTER_BUTTON_X,
                                    controlsY,
                                    SmartTrades.CONTROL_BUTTON_WIDTH,
                                    SmartTrades.CONTROL_BUTTON_HEIGHT)
                            .build());
        }
    }

    @Unique
    private void smarttrades$toggleSelectedFilter() {
        final MerchantOffers offers = this.menu.getOffers();
        if (this.shopItem < 0 || this.shopItem >= offers.size()) {
            return;
        }
        final TradeFilter filter = TradeFilter.fromStack(offers.get(this.shopItem).getResult());
        this.smarttrades$sendCommand(
                String.join(" ", SmartTradesCommands.FILTER_TOGGLE_PATH)
                        + " "
                        + filter.commandArguments());
    }

    @Unique
    private void smarttrades$sendCommand(final String command) {
        if (this.minecraft != null
                && minecraft.player != null
                && minecraft.player.connection != null) {
            minecraft.player.connection.sendCommand(command);
        }
    }
}
