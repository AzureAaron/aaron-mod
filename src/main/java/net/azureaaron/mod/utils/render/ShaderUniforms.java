package net.azureaaron.mod.utils.render;

import com.mojang.renderpearl.api.buffers.GpuBuffer;

import net.azureaaron.mod.utils.Scheduler;

public class ShaderUniforms {
	private static final ChromaSettingsUniform CHROMA_SETTINGS = new ChromaSettingsUniform();

	public static void updateShaderUniforms(float partialTicks) {
		float ticks = Scheduler.INSTANCE.getCurrentTick() + partialTicks;

		CHROMA_SETTINGS.set(ticks);
	}

	public static GpuBuffer getChromaUniform() {
		return CHROMA_SETTINGS.buffer;
	}

	public static void close() {
		CHROMA_SETTINGS.close();
	}
}
