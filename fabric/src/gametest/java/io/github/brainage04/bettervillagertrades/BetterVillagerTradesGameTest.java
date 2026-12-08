package io.github.brainage04.bettervillagertrades;

import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;

public final class BetterVillagerTradesGameTest {
    @GameTest(maxTicks = 40)
    public void generatedVillagerTradesAreMaxed(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.generatedVillagerTradesAreMaxed(helper);
    }

    @GameTest
    public void gamerulesIndependentlyControlBookAndItemTradeOutputs(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.gamerulesIndependentlyControlBookAndItemTradeOutputs(helper);
    }

    @GameTest
    public void bookTradePriceFollowsTheMaxLevelFormula(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.bookTradePriceFollowsTheMaxLevelFormula(helper);
    }

    @GameTest(maxTicks = 40)
    public void generatedBookTradePricesUseTheMaxLevel(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.generatedBookTradePricesUseTheMaxLevel(helper);
    }

    @GameTest(maxTicks = 40)
    public void rerollsUntradedVillagersWithoutProtectedOffers(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.rerollsUntradedVillagersWithoutProtectedOffers(helper);
    }

    @GameTest
    public void filterCommandsValidateAndIsolatePlayers(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.filterCommandsValidateAndIsolatePlayers(helper);
    }

    @GameTest
    public void rejectsIneligibleVillagersAndPreservesEmeralds(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.rejectsIneligibleVillagersAndPreservesEmeralds(helper);
    }

    @GameTest
    public void filtersMatchBothEnchantmentComponents(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.filtersMatchBothEnchantmentComponents(helper);
    }

    @GameTest
    public void registeredGamerulesControlOnlyNewOffers(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.registeredGamerulesControlOnlyNewOffers(helper);
    }

    @GameTest
    public void rerollRecalculatesOpenMerchantResult(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.rerollRecalculatesOpenMerchantResult(helper);
    }

    @GameTest
    public void spectatorsCannotReroll(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.spectatorsCannotReroll(helper);
    }

    @GameTest
    public void offHandEmeraldsPassThrough(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.offHandEmeraldsPassThrough(helper);
    }

    @GameTest
    public void professionsWithoutNoviceTradesAreRejected(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.professionsWithoutNoviceTradesAreRejected(helper);
    }

    @GameTest
    public void levelUpMaximizesOnlyTheNewOffers(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.levelUpMaximizesOnlyTheNewOffers(helper);
    }

    @GameTest
    public void rerollCommandReachesTheWholeTradingRange(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.rerollCommandReachesTheWholeTradingRange(helper);
    }

    @GameTest(maxTicks = 40)
    public void rerollCooldownSpacesRepeatedRerolls(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.rerollCooldownSpacesRepeatedRerolls(helper);
    }

    @GameTest
    public void sneakClickOnUnrerollableVillagerOpensTrading(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.sneakClickOnUnrerollableVillagerOpensTrading(helper);
    }

    @GameTest
    public void savedFiltersSkipVanillaDataFixers(final GameTestHelper helper) {
        BetterVillagerTradesGameTests.savedFiltersSkipVanillaDataFixers(helper);
    }
}
