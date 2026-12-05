package com.tl.ognmartsfix;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Ognmartsfix.MODID)
public class Ognmartsfix {
    public static final String MODID = "ognmartsfix";

    public Ognmartsfix() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        // TODO: DeferredRegister 注册（mod bus）+ 游戏事件监听（MinecraftForge.EVENT_BUS）。
    }
}
