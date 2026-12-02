package net.mcreator.memesleepsound;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;

public class MemeSleepSoundMod implements ModInitializer {
	public static final String MODID = "meme_sleep_sound";

	// Sound event id is "meme_sleep_sound:meme_sleepsound" (same as the original Forge mod);
	// it maps to sleeep1.ogg / sleeep2.ogg through assets/meme_sleep_sound/sounds.json.
	public static final Identifier SLEEP_SOUND_ID = Identifier.fromNamespaceAndPath(MODID, "meme_sleepsound");
	public static final SoundEvent MEME_SLEEPSOUND = Registry.register(
			BuiltInRegistries.SOUND_EVENT, SLEEP_SOUND_ID, SoundEvent.createVariableRangeEvent(SLEEP_SOUND_ID));

	@Override
	public void onInitialize() {
		// Fires on the logical server once a living entity actually starts sleeping in a bed.
		// Beds can only be used at night / during thunder, so this matches the original
		// "play the sound when sleeping and it is not day" behavior.
		EntitySleepEvents.START_SLEEPING.register((entity, sleepingPos) -> {
			if (!(entity instanceof Player)) {
				return;
			}
			if (entity.level().isClientSide()) {
				return;
			}
			// Heard by everyone near the bed, volume 2, pitch 1, NEUTRAL category (same as original).
			entity.level().playSound(null, sleepingPos, MEME_SLEEPSOUND, SoundSource.NEUTRAL, 2.0F, 1.0F);
		});
	}
}
