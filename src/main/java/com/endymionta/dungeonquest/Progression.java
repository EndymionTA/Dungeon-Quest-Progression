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
 static {
  ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
  b.push("caps");
  for (String id : new String[]{"attribute.name.generic.max_health","attribute.name.generic.knockback_resistance","attribute.name.generic.movement_speed","attribute.name.generic.attack_damage","attribute.name.generic.attack_speed","attribute.name.generic.luck","attribute.name.epicfight.staminar","attribute.name.epicfight.stamina_regen","attribute.name.epicfight.stun_armor","attribute.name.epicfight.armor_negation","attribute.name.epicfight.impact","attribute.name.generic.critical_rate","attribute.name.generic.critical_damage","attribute.name.generic.draw_speed","attribute.name.generic.arrow_damage"}) {
   CAPS.put(id,b.defineInRange(id.replace('.', '_'),20,0,10000));
  }
  b.pop();
  SPEC=b.build();
 }
 public Progression() { ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER,SPEC); }
 public static int cap(String id) { var value=CAPS.get(id); return value==null?0:value.get(); }
}
