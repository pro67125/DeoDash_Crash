package com.example.deodashcrash;
import net.minecraft.client.MinecraftClient; import net.minecraft.entity.LivingEntity;
public class TargetGlow { private static LivingEntity previous; public static void tick(){MinecraftClient mc=MinecraftClient.getInstance();Module m=ModuleManager.getModule("Attack Aura");LivingEntity next=m instanceof KillAura k&&k.isEnabled()?k.getCurrentTarget():null;if(previous!=null&&previous!=next)previous.setGlowing(false);if(next!=null)next.setGlowing(true);previous=next;} }
