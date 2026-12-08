package com.endymionta.dungeonquest.mixin;
import com.endymionta.dungeonquest.Progression;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
@Mixin(targets="com.playerstats.client.StatsScreen",remap=false)
public abstract class ClientCostMixin {
 @Unique private int dqprogression$count;
 @ModifyVariable(method="m_88315_(Lnet/minecraft/client/gui/GuiGraphics;IIF)V",at=@At(value="STORE",ordinal=0),index=11,remap=false,require=1)
 private int dqCaptureCount(int count) {
  dqprogression$count=count;
  return count;
 }
 @ModifyVariable(method="m_88315_(Lnet/minecraft/client/gui/GuiGraphics;IIF)V",at=@At(value="STORE",ordinal=0),index=12,remap=false,require=1)
 private int dqDisplayCost(int original) {
  return Progression.xpCost(dqprogression$count);
 }
}
