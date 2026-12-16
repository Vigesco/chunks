package gg.vigesco.chunks;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class ChunksModTest {
	@Test
	void englishTranslationsUseTheModNamespace() {
		String path = "/assets/" + ChunksMod.ID + "/lang/en_us.json";
		assertNotNull(getClass().getResource(path), path);
	}
}
