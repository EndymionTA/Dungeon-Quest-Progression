package com.endymionta.dungeonquest;
import java.util.Map;
import java.util.LinkedHashMap;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.common.Mod;
@Mod("dqprogression")
public final class Progression {
 private static final Map<String, ForgeConfigSpec.IntValue> CAPS = new LinkedHashMap<>();
 private static final ForgeConfigSpec SPEC;
 private static final ForgeConfigSpec.IntValue[] COSTS = new ForgeConfigSpec.IntValue[6];
 private static final ForgeConfigSpec.IntValue[] THRESHOLDS = new ForgeConfigSpec.IntValue[5];
 static {
  ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
  b.push("caps");
  for (String id : new String[]{"attribute.name.generic.max_health","attribute.name.generic.knockback_resistance","attribute.name.generic.movement_speed","attribute.name.generic.attack_damage","attribute.name.generic.attack_speed","attribute.name.generic.luck","attribute.name.epicfight.staminar","attribute.name.epicfight.stamina_regen","attribute.name.epicfight.stun_armor","attribute.name.epicfight.armor_negation","attribute.name.epicfight.impact","attribute.name.generic.critical_rate","attribute.name.generic.critical_damage","attribute.name.generic.draw_speed","attribute.name.generic.arrow_damage"}) {
   CAPS.put(id,b.defineInRange(id.replace('.', '_'),20,0,10000));
  }
  b.pop();
  b.push("xpCosts");
  int[] defaults = {5,10,15,20,25,30};
  int[] thresholds = {10,25,50,75,100};
  for (int i=0;i<6;i++) COSTS[i]=b.defineInRange("tier"+i+"Cost",defaults[i],1,10000);
  for (int i=0;i<5;i++) THRESHOLDS[i]=b.defineInRange("tier"+(i+1)+"Start",thresholds[i],1,150000);
  b.pop();
  SPEC=b.build();
 }
 public Progression() { ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER,SPEC); }
 public static int xpCost(int count) {
  int tier=0, previous=0;
  for (int i=0;i<5;i++) {
   int threshold=Math.max(previous+1,THRESHOLDS[i].get());
   if(count<threshold) break;
   tier=i+1;
   previous=threshold;
  }
  return COSTS[tier].get();
 }
 public static int cap(String id) { var value=CAPS.get(id); return value==null?0:value.get(); }
}
