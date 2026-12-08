package io.github.brainage04.bettervillagertrades;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public record TradeFilter(Identifier item, Optional<Identifier> enchantment) {
    public static final Codec<TradeFilter> CODEC =
            RecordCodecBuilder.create(
                    instance ->
                            instance.group(
                                            Identifier.CODEC
                                                    .fieldOf("item")
                                                    .forGetter(TradeFilter::item),
                                            Identifier.CODEC
                                                    .optionalFieldOf("enchantment")
                                                    .forGetter(TradeFilter::enchantment))
                                    .apply(instance, TradeFilter::new));

    public static TradeFilter fromStack(final ItemStack stack) {
        final Identifier item = BuiltInRegistries.ITEM.getKey(stack.getItem());
        final Optional<Identifier> enchantment =
                firstEnchantment(
                                stack.getOrDefault(
                                        DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY))
                        .or(
                                () ->
                                        firstEnchantment(
                                                stack.getOrDefault(
                                                        DataComponents.ENCHANTMENTS,
                                                        ItemEnchantments.EMPTY)));
        return new TradeFilter(item, enchantment);
    }

    public boolean matches(final ItemStack stack) {
        if (!this.item.equals(BuiltInRegistries.ITEM.getKey(stack.getItem()))) {
            return false;
        }
        return this.enchantment.isEmpty()
                || containsEnchantment(
                        stack.getOrDefault(
                                DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY),
                        this.enchantment.get())
                || containsEnchantment(
                        stack.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY),
                        this.enchantment.get());
    }

    public String commandArguments() {
        return this.item + this.enchantment.map(id -> " " + id).orElse("");
    }

    public Component description() {
        return this.enchantment
                .<Component>map(
                        id ->
                                Component.translatableWithFallback(
                                        "bettervillagertrades.filter.enchanted",
                                        "%s with %s",
                                        this.item.toString(),
                                        id.toString()))
                .orElseGet(() -> Component.literal(this.item.toString()));
    }

    private static Optional<Identifier> firstEnchantment(final ItemEnchantments enchantments) {
        return enchantments.keySet().stream()
                .map(Holder<Enchantment>::unwrapKey)
                .flatMap(Optional::stream)
                .map(key -> key.identifier())
                .sorted()
                .findFirst();
    }

    private static boolean containsEnchantment(
            final ItemEnchantments enchantments, final Identifier expected) {
        return enchantments.keySet().stream()
                .map(Holder<Enchantment>::unwrapKey)
                .flatMap(Optional::stream)
                .anyMatch(key -> key.identifier().equals(expected));
    }
}
