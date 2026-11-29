package net.azureaaron.mod.mixins.accessors;

import java.nio.ByteBuffer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import com.mojang.renderpearl.backend.opengl.DirectStateAccess;

@Mixin(DirectStateAccess.class)
public interface DirectStateAccessInvoker {

	@Invoker
	void invokeBufferData(int buffer, ByteBuffer data, int usage);
}
