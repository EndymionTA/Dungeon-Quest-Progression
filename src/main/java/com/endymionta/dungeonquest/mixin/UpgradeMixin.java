package com.endymionta.dungeonquest.mixin;
import java.util.Set;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets="com.playerstats.event.PlayerAttributePersistence", remap=false)
public abstract class UpgradeMixin {
 private static final Set<String> DQ_ALLOWED = Set.of(
 "attribute.name.generic.max_health", "attribute.name.generic.knockback_resistance",
 "attribute.name.generic.movement_speed", "attribute.name.generic.attack_damage",
 "attribute.name.generic.attack_speed", "attribute.name.generic.luck",
 "attribute.name.epicfight.staminar", "attribute.name.epicfight.stamina_regen",
 "attribute.name.epicfight.stun_armor", "attribute.name.epicfight.armor_negation",
 "attribute.name.epicfight.impact");
 @Inject(method="upgradeAttribute", at=@At("HEAD"), cancellable=true, remap=false)
 private static void dqGuard(LivingEntity target, ServerPlayer sender, String id, CallbackInfo ci) {
  if (target != sender || sender == null) { ci.cancel(); return; }
  ResourceLocation key = ResourceLocation.tryParse(id);
  var attribute = key == null ? null : BuiltInRegistries.ATTRIBUTE.getOptional(key).orElse(null);
  if (attribute == null || !DQ_ALLOWED.contains(attribute.getDescriptionId())) {
   sender.sendSystemMessage(Component.literal("This attribute is not available for progression."));
   ci.cancel(); return;
  }
  int count = sender.getPersistentData().getCompound("PlayerStatsUpgrades").getInt(key.toString());
  if (count < 0 || count >= 20) {
   sender.sendSystemMessage(Component.literal("Attribute upgrade limit reached (20)."));
   ci.cancel();
  }
 }
}
