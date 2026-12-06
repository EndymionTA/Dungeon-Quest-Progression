package com.endymionta.dungeonquest.mixin;
import com.endymionta.dungeonquest.Progression;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(targets="com.playerstats.event.PlayerAttributePersistence", remap=false)
public abstract class UpgradeMixin {
 @Unique private static boolean dqprogression$allowed(ServerPlayer player, Attribute attribute) {
  if (attribute==null || !player.getAttributes().hasAttribute(attribute)) return false;
  var key=BuiltInRegistries.ATTRIBUTE.getKey(attribute);
  if(key==null) return false;
  int cap=Progression.cap(attribute.getDescriptionId());
  int count=player.getPersistentData().getCompound("PlayerStatsUpgrades").getInt(key.toString());
  return count>=0 && count<cap;
 }
 @Inject(method="upgradeAttribute(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/server/level/ServerPlayer;Ljava/lang/String;)V", at=@At("HEAD"), cancellable=true, remap=false)
 private static void dqGuard(LivingEntity target, ServerPlayer sender, String id, CallbackInfo ci) {
  if (sender==null || target!=sender) { ci.cancel(); return; }
  ResourceLocation key=id==null?null:ResourceLocation.tryParse(id);
  Attribute attribute=key==null?null:BuiltInRegistries.ATTRIBUTE.getOptional(key).orElse(null);
  if (!dqprogression$allowed(sender,attribute)) {
   sender.sendSystemMessage(Component.literal("Attribute unavailable or upgrade limit reached."));
   ci.cancel();
  }
 }
 @Inject(method="applyUpgrade(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/ai/attributes/Attribute;)V",at=@At("HEAD"),cancellable=true,remap=false)
 private static void dqGuardDirect(LivingEntity target, Attribute attribute, CallbackInfo ci) {
  if (!(target instanceof ServerPlayer player) || !dqprogression$allowed(player,attribute)) ci.cancel();
 }
}
