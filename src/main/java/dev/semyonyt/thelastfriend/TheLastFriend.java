package dev.semyonyt.thelastfriend;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class TheLastFriend implements ModInitializer {
    public static final String MOD_ID = "thelastfriend";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("The Last Friend is initializing");
        ServerLifecycleEvents.SERVER_STARTED.register(server ->
                LOGGER.info("The Last Friend server hooks are ready"));
    }
}
