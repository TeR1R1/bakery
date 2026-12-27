package com.renyigesai.bakeries.compat.patchouli;

import com.renyigesai.bakeries.BakeriesMod;
import com.renyigesai.bakeries.util.ItemUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import vazkii.patchouli.api.PatchouliAPI;

/**
 * 帕秋莉手册（Patchouli）联动代理类，隔离对 Patchouli API 的直接引用。
 */
public class PatchouliCompat {
    private static final ResourceLocation BAKING_GUIDE_ID = new ResourceLocation(BakeriesMod.MODID, "baking_guide");

    /**
     * 向玩家发放带有 bakeries:baking_guide 标签的烘焙指南手册（仅在服务端执行）。
     */
    public static void giveBakingGuide(Player player) {
        if (player == null || player.level().isClientSide()) {
            return;
        }
        ItemStack bookStack = PatchouliAPI.get().getBookStack(BAKING_GUIDE_ID);
        if (!bookStack.isEmpty()) {
            ItemUtils.givePlayerItem(player, bookStack);
        }
    }
}
