package net.azureaaron.mod.utils.render;

import java.util.Optional;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;

import net.azureaaron.mod.Main;
import net.azureaaron.mod.annotations.Init;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitPipelineSet;

public class AaronModRenderPipelines {
	// Snippets
	private static final RenderPipeline.Snippet FILLED_BOX_SNIPPET = RenderPipeline.builder(RenderPipelines.DEBUG_FILLED_SNIPPET)
			.withVertexShader(Main.id("core/filled_box"))
			.withBindGroupLayout(AaronModBindGroupLayouts.BOX_DATA)
			.withVertexBinding(0, DefaultVertexFormat.POSITION)
			.withCull(false)
			.buildSnippet();
	private static final RenderPipeline.Snippet OIT_FILLED_BOX_SNIPPET = RenderPipeline.builder(RenderPipelines.OIT_DEBUG_FILLED_SNIPPET)
			.withVertexShader(Main.id("core/filled_box"))
			.withBindGroupLayout(AaronModBindGroupLayouts.BOX_DATA)
			.withVertexBinding(0, DefaultVertexFormat.POSITION)
			.withCull(false)
			.buildSnippet();
	private static final RenderPipeline.Snippet OUTLINED_BOX_SNIPPET = RenderPipeline.builder(RenderPipelines.LINES_SNIPPET)
			.withVertexShader(Main.id("core/outlined_box"))
			.withBindGroupLayout(AaronModBindGroupLayouts.OUTLINED_BOX_DATA)
			.withVertexBinding(0, AaronModVertexFormats.POSITION_NORMAL)
			.withColorTargetState(ColorTargetState.DEFAULT)
			.buildSnippet();
	private static final RenderPipeline.Snippet OIT_OUTLINED_BOX_SNIPPET = RenderPipeline.builder(RenderPipelines.OIT_LINES_SNIPPET)
			.withVertexShader(Main.id("core/outlined_box"))
			.withBindGroupLayout(AaronModBindGroupLayouts.OUTLINED_BOX_DATA)
			.withVertexBinding(0, AaronModVertexFormats.POSITION_NORMAL)
			.buildSnippet();

	private static final RenderPipeline.Snippet CHROMA_TEXT_SNIPPET = RenderPipeline.builder()
			.withVertexShader(Main.id("core/chroma_text"))
			.withFragmentShader(Main.id("core/chroma_text"))
			.withShaderDefine("AARON_MOD_CHROMA")
			.withBindGroupLayout(AaronModBindGroupLayouts.CHROMA)
			.buildSnippet();

	// Chroma Text
	public static final RenderPipeline CHROMA_TEXT = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.WORLD_TEXT_SNIPPET, CHROMA_TEXT_SNIPPET)
			.withLocation(Main.id("pipeline/chroma_text"))
			.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
			.build());
	public static final OitPipelineSet OIT_CHROMA_TEXT = RenderPipelines.register(OitPipelineSet.builder("chroma_text", RenderPipeline.builder(RenderPipelines.WORLD_TEXT_SNIPPET, CHROMA_TEXT_SNIPPET))
			.build());
	public static final RenderPipeline CHROMA_GUI_TEXT = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.GUI_TEXT_SNIPPET, CHROMA_TEXT_SNIPPET)
			.withLocation(Main.id("pipeline/chroma_gui_text"))
			.build());
	public static final RenderPipeline CHROMA_TEXT_GREYSCALE = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.WORLD_TEXT_SNIPPET, CHROMA_TEXT_SNIPPET)
			.withLocation(Main.id("pipeline/chroma_text_greyscale"))
			.withShaderDefine("IS_GRAYSCALE")
			.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
			.build());
	public static final OitPipelineSet OIT_CHROMA_TEXT_GRAYSCALE = RenderPipelines.register(OitPipelineSet.builder("chroma_text_grayscale", RenderPipeline.builder(RenderPipelines.WORLD_TEXT_SNIPPET, CHROMA_TEXT_SNIPPET)
			.withShaderDefine("IS_GRAYSCALE"))
			.build());
	public static final RenderPipeline CHROMA_GUI_TEXT_GREYSCALE = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.GUI_TEXT_SNIPPET, CHROMA_TEXT_SNIPPET)
			.withLocation(Main.id("pipeline/chroma_gui_text_greyscale"))
			.withShaderDefine("IS_GRAYSCALE")
			.build());
	public static final RenderPipeline CHROMA_TEXT_POLYGON_OFFSET = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.WORLD_TEXT_SNIPPET, CHROMA_TEXT_SNIPPET)
			.withLocation(Main.id("pipeline/chroma_text_polygon_offset"))
			.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
			.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, true, 1.0F, 10.0F))
			.build());
	public static final OitPipelineSet OIT_CHROMA_TEXT_POLYGON_OFFSET = RenderPipelines.register(OitPipelineSet.builder("chroma_text_polygon_offset", RenderPipeline.builder(RenderPipelines.WORLD_TEXT_SNIPPET, CHROMA_TEXT_SNIPPET))
			.build());
	public static final RenderPipeline CHROMA_TEXT_GREYSCALE_POLYGON_OFFSET = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.WORLD_TEXT_SNIPPET, CHROMA_TEXT_SNIPPET)
			.withLocation(Main.id("pipeline/chroma_text_greyscale_polygon_offset"))
			.withShaderDefine("IS_GRAYSCALE")
			.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
			.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, true, 1.0F, 10.0F))
			.build());
	public static final OitPipelineSet OIT_CHROMA_TEXT_GRAYSCALE_POLYGON_OFFSET = RenderPipelines.register(OitPipelineSet.builder("chroma_text_grayscale_polygon_offset", RenderPipeline.builder(RenderPipelines.WORLD_TEXT_SNIPPET, CHROMA_TEXT_SNIPPET).withShaderDefine("IS_GRAYSCALE"))
			.build());
	public static final RenderPipeline CHROMA_TEXT_SEE_THROUGH = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.TEXT_SNIPPET, CHROMA_TEXT_SNIPPET)
			.withLocation(Main.id("pipeline/chroma_text_see_through"))
			.withShaderDefine("IS_SEE_THROUGH")
			.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
			.withDepthStencilState(Optional.empty())
			.build());
	public static final RenderPipeline CHROMA_TEXT_GREYSCALE_SEE_THROUGH = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.TEXT_SNIPPET, CHROMA_TEXT_SNIPPET)
			.withLocation(Main.id("pipeline/chroma_text_greyscale_see_through"))
			.withShaderDefine("IS_GRAYSCALE")
			.withShaderDefine("IS_SEE_THROUGH")
			.withColorTargetState(ColorTargetState.DEFAULT)
			.withDepthStencilState(Optional.empty())
			.build());
	public static final RenderPipeline CHROMA_GUI = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.GUI_SNIPPET)
			.withLocation(Main.id("pipeline/chroma_gui"))
			.withVertexShader(Main.id("core/chroma_gui"))
			.withFragmentShader(Main.id("core/chroma_gui"))
			.withBindGroupLayout(AaronModBindGroupLayouts.CHROMA)
			.build());

	// Instancing
	public static final RenderPipeline FILLED_INSTANCED = RenderPipelines.register(RenderPipeline.builder(FILLED_BOX_SNIPPET)
			.withLocation(Main.id("pipeline/debug_filled_box_instanced"))
			.build());
	public static final RenderPipeline FILLED_THROUGH_WALLS_INSTANCED = RenderPipelines.register(RenderPipeline.builder(FILLED_BOX_SNIPPET)
			.withLocation(Main.id("pipeline/debug_filled_box_through_walls_instanced"))
			.withDepthStencilState(Optional.empty())
			.build());
	public static final OitPipelineSet OIT_FILLED_INSTANCED = RenderPipelines.register(OitPipelineSet.builder("debug_filled_box_instanced", RenderPipeline.builder(OIT_FILLED_BOX_SNIPPET))
			.build());
	public static final RenderPipeline FILLED_THROUGH_WALLS = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.DEBUG_FILLED_SNIPPET)
			.withLocation(Main.id("pipeline/debug_filled_box_through_walls"))
			.withDepthStencilState(Optional.empty())
			.build());
	public static final RenderPipeline OUTLINED_BOX_INSTANCED = RenderPipelines.register(RenderPipeline.builder(OUTLINED_BOX_SNIPPET)
			.withLocation(Main.id("pipeline/outlined_box_instanced"))
			.build());
	public static final RenderPipeline OUTLINED_BOX_THROUGH_WALLS_INSTANCED = RenderPipelines.register(RenderPipeline.builder(OUTLINED_BOX_SNIPPET)
			.withLocation(Main.id("pipeline/outlined_box_through_walls_instanced"))
			.withDepthStencilState(Optional.empty())
			.build());
	public static final OitPipelineSet OIT_OUTLINED_BOX_INSTANCED = RenderPipelines.register(OitPipelineSet.builder("outlined_box_instanced", RenderPipeline.builder(OIT_OUTLINED_BOX_SNIPPET))
			.build());

	// Others
	public static final RenderPipeline LINES_THROUGH_WALLS = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.LINES_SNIPPET)
			.withLocation(Main.id("pipeline/lines_through_walls"))
			.withColorTargetState(ColorTargetState.DEFAULT)
			.withDepthStencilState(Optional.empty())
			.build());
	public static final RenderPipeline BLURRED_RECTANGLE = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.GUI_SNIPPET)
			.withLocation(Main.id("pipeline/blurred_rectangle"))
			.withVertexShader("core/position_color")
			.withFragmentShader(Main.id("core/box_blur"))
			.withBindGroupLayout(BindGroupLayouts.SAMPLER0)
			.withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
			.withPrimitiveTopology(PrimitiveTopology.QUADS)
			.build());

	@Init
	public static void init() {}
}
