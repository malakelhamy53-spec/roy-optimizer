package dev.royopt.client.mixin;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Skips creating the particles that cause the most lag when end crystals
 * and respawn anchors explode. Visual only: no gameplay is changed.
 */
@Mixin(ParticleEngine.class)
public class ParticleEngineMixin {

	@Inject(method = "createParticle", at = @At("HEAD"), cancellable = true)
	private void royopt$skipHeavyParticles(ParticleOptions options, double x, double y, double z,
			double xd, double yd, double zd, CallbackInfoReturnable<Particle> cir) {
		if (options.getType() == ParticleTypes.EXPLOSION
				|| options.getType() == ParticleTypes.EXPLOSION_EMITTER
				|| options.getType() == ParticleTypes.SMOKE
				|| options.getType() == ParticleTypes.LARGE_SMOKE) {
			cir.setReturnValue(null);
		}
	}
}
