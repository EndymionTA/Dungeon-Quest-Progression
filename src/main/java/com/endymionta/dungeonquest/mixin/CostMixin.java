package com.endymionta.dungeonquest.mixin;
import com.endymionta.dungeonquest.Progression;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
@Mixin(targets="com.playerstats.event.PlayerAttributePersistence",remap=false)
public abstract class CostMixin {
 @ModifyVariable(method="upgradeAttribute(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/server/level/ServerPlayer;Ljava/lang/String;)V",at=@At(value="STORE",ordinal=0),index=9,remap=false,require=1)
 private static int dqCost(int original, LivingEntity target, ServerPlayer sender, String id) {
  return Progression.xpCost(target.getPersistentData().getInt("PlayerStatsUpgradeCount"));
 }
}
