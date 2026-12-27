package com.example.deodashcrash;
import net.minecraft.client.MinecraftClient;import net.minecraft.entity.player.PlayerEntity;
public class FriendESP extends Module{public FriendESP(){super("Friend ESP","Подсвечивает друзей зелёным контуром",Category.RENDER,0);}public static void registerRenderer(){}@Override public void onTick(){MinecraftClient mc=MinecraftClient.getInstance();if(mc.world==null)return;for(PlayerEntity p:mc.world.getPlayers())if(p!=mc.player)p.setGlowing(isEnabled()&&FriendManager.isFriend(p.getName().getString()));}}
