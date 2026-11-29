#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:globals.glsl>
#include <aaron-mod:chroma.glsl>

layout(location = 0) in vec4 vertexColor;

layout(location = 0) out vec4 fragColor;

void main() {
	vec4 colour = applyChromaColour(vertexColor, 1.0);

	if (colour.a == 0.0) {
		discard;
	}

	fragColor = colour * ColorModulator;
}
