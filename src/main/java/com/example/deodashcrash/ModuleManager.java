package com.example.deodashcrash;
import java.util.ArrayList; import java.util.List;
public class ModuleManager { private static final List<Module> MODULES=new ArrayList<>(); public static void register(Module m){MODULES.add(m);} public static List<Module> getModules(){return MODULES;} public static Module getModule(String n){for(Module m:MODULES)if(m.getName().equalsIgnoreCase(n))return m;return null;} public static void tickAll(){for(Module m:MODULES)if(m.isEnabled())m.onTick();} }
