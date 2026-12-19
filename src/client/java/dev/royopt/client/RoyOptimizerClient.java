package dev.royopt.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RoyOptimizerClient implements ClientModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger("royoptimizer");

	@Override
	public void onInitializeClient() {
		LOGGER.info("Roy Optimizer loaded: heavy explosion/smoke particles are skipped.");
	}
}
