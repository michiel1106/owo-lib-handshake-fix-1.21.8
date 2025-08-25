package bikerboys.owolibhandshakefix.mixin;

import io.wispforest.owo.network.OwoHandshake;
import io.wispforest.owo.util.OwoFreezer;
import io.wispforest.owo.util.ServicesFrozenException;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(OwoHandshake.class)
public class OwOHandshakeMixin {


	@Inject(at = @At("HEAD"), method = "requireHandshake", cancellable = true)
	private static void init(CallbackInfo info) {
		if (OwoFreezer.isFrozen()) {
			throw new ServicesFrozenException("The oωo handshake may only be made required during mod initialization");
		}
		info.cancel();
	}
}