package bikerboys.owolibhandshakefix;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OwOlibhandshakefix implements ModInitializer {
	public static final String MOD_ID = "owo-lib-handshake-fix";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Initialized owo lib handshake fix, meaning that players will not need owo lib to join the server.");
	}
}