package io.github.brainage04.bettervillagertrades;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.core.UUIDUtil;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

public final class PlayerTradeFilters extends SavedData {
    private static final Codec<PlayerTradeFilters> CODEC =
            RecordCodecBuilder.create(
                    instance ->
                            instance.group(
                                            Codec.unboundedMap(
                                                            UUIDUtil.STRING_CODEC,
                                                            TradeFilter.CODEC.listOf())
                                                    .optionalFieldOf("filters", Map.of())
                                                    .forGetter(PlayerTradeFilters::snapshot))
                                    .apply(instance, PlayerTradeFilters::new));

    // No vanilla datafixer applies to mod data. Both loaders skip datafixing for a null type:
    // Fabric
    // API's fabric-object-builder-api-v1 SavedDataStorageMixin.handleNullDataFixType and NeoForge's
    // SavedDataType/SavedDataStorage patches (26.3.0.99).
    public static final SavedDataType<PlayerTradeFilters> TYPE =
            new SavedDataType<>(
                    BetterVillagerTrades.of("player_trade_filters"),
                    PlayerTradeFilters::new,
                    CODEC,
                    null);

    private final Map<UUID, List<TradeFilter>> filters = new HashMap<>();

    public PlayerTradeFilters() {}

    private PlayerTradeFilters(final Map<UUID, List<TradeFilter>> filters) {
        filters.forEach((player, entries) -> this.filters.put(player, unique(entries)));
    }

    public static PlayerTradeFilters get(final MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(TYPE);
    }

    public List<TradeFilter> get(final ServerPlayer player) {
        return this.get(player.getUUID());
    }

    List<TradeFilter> get(final UUID player) {
        return List.copyOf(this.filters.getOrDefault(player, List.of()));
    }

    public boolean add(final ServerPlayer player, final TradeFilter filter) {
        return this.add(player.getUUID(), filter);
    }

    boolean add(final UUID player, final TradeFilter filter) {
        final List<TradeFilter> playerFilters =
                this.filters.computeIfAbsent(player, ignored -> new ArrayList<>());
        if (playerFilters.contains(filter)) {
            return false;
        }
        playerFilters.add(filter);
        this.setDirty();
        return true;
    }

    public boolean remove(final ServerPlayer player, final TradeFilter filter) {
        return this.remove(player.getUUID(), filter);
    }

    boolean remove(final UUID player, final TradeFilter filter) {
        final List<TradeFilter> playerFilters = this.filters.get(player);
        if (playerFilters == null || !playerFilters.remove(filter)) {
            return false;
        }
        if (playerFilters.isEmpty()) {
            this.filters.remove(player);
        }
        this.setDirty();
        return true;
    }

    public boolean toggle(final ServerPlayer player, final TradeFilter filter) {
        return this.remove(player, filter) ? false : this.add(player, filter);
    }

    public boolean clear(final ServerPlayer player) {
        return this.clear(player.getUUID());
    }

    boolean clear(final UUID player) {
        if (this.filters.remove(player) == null) {
            return false;
        }
        this.setDirty();
        return true;
    }

    public Optional<TradeFilter> protectedBy(
            final ServerPlayer player, final MerchantOffers offers) {
        return this.protectedBy(player.getUUID(), offers);
    }

    Optional<TradeFilter> protectedBy(final UUID player, final MerchantOffers offers) {
        for (TradeFilter filter : this.get(player)) {
            if (offers.stream().anyMatch(offer -> filter.matches(offer.getResult()))) {
                return Optional.of(filter);
            }
        }
        return Optional.empty();
    }

    private Map<UUID, List<TradeFilter>> snapshot() {
        final Map<UUID, List<TradeFilter>> copy = new HashMap<>();
        this.filters.forEach((player, entries) -> copy.put(player, List.copyOf(entries)));
        return Map.copyOf(copy);
    }

    private static List<TradeFilter> unique(final List<TradeFilter> entries) {
        return new ArrayList<>(new LinkedHashSet<>(entries));
    }
}
