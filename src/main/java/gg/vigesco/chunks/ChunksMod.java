package gg.vigesco.chunks;

import net.neoforged.fml.common.Mod;

/** NeoForge entry point shared by the client and the dedicated server. */
@Mod(ChunksMod.ID)
public final class ChunksMod {
	/** Namespace for this mod's resources and registry entries. */
	public static final String ID = "vigesco_chunks";

	/** NeoForge constructs this entry point on both physical sides. */
	public ChunksMod() {
	}
}
