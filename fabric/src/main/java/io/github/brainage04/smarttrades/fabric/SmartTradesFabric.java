package io.github.brainage04.smarttrades.fabric;

import io.github.brainage04.smarttrades.SmartTrades;
import io.github.brainage04.smarttrades.SmartTradesCommands;
import io.github.brainage04.smarttrades.TradeRerollService;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.world.level.gamerules.GameRuleCategory;

public final class SmartTradesFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        SmartTrades.initialize(
                rule ->
                        GameRuleBuilder.forBoolean(rule.defaultValue())
                                .category(GameRuleCategory.MISC)
                                .buildAndRegister(SmartTrades.of(rule.name())));
        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) ->
                        SmartTradesCommands.register(dispatcher));
        UseEntityCallback.EVENT.register(
                (player, world, hand, entity, hitResult) ->
                        TradeRerollService.interact(player, entity, hand));
    }
}
