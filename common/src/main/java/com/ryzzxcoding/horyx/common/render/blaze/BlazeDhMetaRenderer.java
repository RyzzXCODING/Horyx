package com.ryzzxcoding.horyx.common.render.blaze;

#if MC_VER <= MC_1_21_10
public class BlazeDhMetaRenderer {}

#else

import com.ryzzxcoding.horyx.api.methods.events.abstractEvents.DhApiAfterColorDepthTextureCreatedEvent;
import com.ryzzxcoding.horyx.api.methods.events.sharedParameterObjects.DhApiRenderParam;
import com.ryzzxcoding.horyx.api.methods.events.sharedParameterObjects.DhApiTextureCreatedParam;
import com.ryzzxcoding.horyx.common.render.blaze.apply.BlazeDhCopyRenderer;
import com.ryzzxcoding.horyx.common.render.blaze.wrappers.texture.BlazeTextureViewWrapper;
import com.ryzzxcoding.horyx.common.render.blaze.wrappers.texture.BlazeTextureWrapper;
import com.ryzzxcoding.horyx.common.wrappers.minecraft.MinecraftRenderWrapper;
import com.ryzzxcoding.horyx.core.dependencyInjection.SingletonInjector;
import com.ryzzxcoding.horyx.core.render.DhApiRenderProxy;
import com.ryzzxcoding.horyx.coreapi.util.ColorUtil;
import com.ryzzxcoding.horyx.core.wrapperInterfaces.minecraft.IMinecraftRenderWrapper;
import com.ryzzxcoding.horyx.api.interfaces.render.renderDef.IDhApiMetaRenderer;
import com.ryzzxcoding.horyx.coreapi.DependencyInjection.ApiEventInjector;

#if MC_VER <= MC_26_3_0
#else
import com.ryzzxcoding.horyx.common.render.blaze.apply.BlazeDhMcCompositeRenderer;
#endif

import java.awt.*;

public class BlazeDhMetaRenderer implements IDhApiMetaRenderer
{
	public static final BlazeDhMetaRenderer INSTANCE = new BlazeDhMetaRenderer();
	
	private static final IMinecraftRenderWrapper MC_RENDER = SingletonInjector.INSTANCE.get(IMinecraftRenderWrapper.class);
	
	
	public final BlazeTextureWrapper dhDepthTextureWrapper = BlazeTextureWrapper.createDepth("DhDepthTexture");
	public final BlazeTextureWrapper dhColorTextureWrapper = BlazeTextureWrapper.createColor("DhColorTexture");
	public final BlazeTextureViewWrapper mcColorTextureWrapper = new BlazeTextureViewWrapper();
	
	
	
	//=============//
	// constructor //
	//=============//
	//region
	
	private BlazeDhMetaRenderer() { }
	
	//endregion
	
	
	
	//=================//
	// pre/post render //
	//=================//
	//region
	
	@Override
	public void runRenderPassSetup(DhApiRenderParam renderParams)
	{
		int oldWidth = this.dhDepthTextureWrapper.getWidth();
		int oldHeight = this.dhDepthTextureWrapper.getHeight();
		
		boolean texturesChanged = false;
		texturesChanged = this.dhDepthTextureWrapper.tryCreateOrResizeToScreenSize() | texturesChanged;
		texturesChanged = this.dhColorTextureWrapper.tryCreateOrResizeToScreenSize() | texturesChanged;
		
		DhApiRenderProxy.activeBlazeDhDepthTextureWrapper = this.dhDepthTextureWrapper;
		DhApiRenderProxy.activeBlazeDhColorTextureWrapper = this.dhColorTextureWrapper;
		
		if (texturesChanged)
		{
			int newTextureWidth = MC_RENDER.getTargetFramebufferViewportWidth();
			int newTextureHeight = MC_RENDER.getTargetFramebufferViewportHeight();
			
			DhApiTextureCreatedParam textureCreatedParam = new DhApiTextureCreatedParam(
				oldWidth, oldHeight,
				newTextureWidth, newTextureHeight
			);
			ApiEventInjector.INSTANCE.fireAllEvents(DhApiAfterColorDepthTextureCreatedEvent.class, textureCreatedParam);
		}
	}
	
	@Override
	public void runRenderPassCleanup(DhApiRenderParam renderParams) {}
	
	@Override
	public void copyToMcTexture(DhApiRenderParam renderParams)
	{
		#if MC_VER <= MC_26_3_0
		// When Iris shaders are active, Iris handles the composite in its shader
		// so we don't need to copy to MC's texture (and it would fail due to render pass conflict)
		com.ryzzxcoding.horyx.core.wrapperInterfaces.modAccessor.IIrisAccessor irisAccessor = 
			com.ryzzxcoding.horyx.core.dependencyInjection.ModAccessorInjector.INSTANCE.get(
				com.ryzzxcoding.horyx.core.wrapperInterfaces.modAccessor.IIrisAccessor.class);
		if (irisAccessor != null && irisAccessor.isShaderPackInUse()) {
			return;
		}
		
		this.mcColorTextureWrapper.tryWrap(MinecraftRenderWrapper.INSTANCE.getRenderTarget().getColorTexture());
		BlazeDhCopyRenderer.INSTANCE.render(this.dhColorTextureWrapper, this.mcColorTextureWrapper);
		#else
		// MC 26.4 clears its color/depth and renders the sky inside its main render pass,
		// so DH has to be composited into that pass later
		// (see MixinLevelRenderer and BlazeDhMcCompositeRenderer)
		BlazeDhMcCompositeRenderer.INSTANCE.uploadUniforms(renderParams);
		#endif
	}
	
	//endregion
	
	
	
	//================//
	// clear textures //
	//================//
	//region
	
	@Override
	public void clearDhDepthAndColorTextures(DhApiRenderParam renderParams)
	{
		this.dhDepthTextureWrapper.clearDepth(renderParams.renderDefinition.getDepthDirection().farDepth);
		
		Color color = MC_RENDER.getSkyColor();
		
		this.dhColorTextureWrapper.clearColor(
			// alpha of 0 done as a check to make sure DH is only applied to MC's framebuffer
			// where DH pixels were drawn
			ColorUtil.argbToInt(
				0,
				color.getRed(),
				color.getGreen(),
				color.getBlue()
			)
		);
	}
	
	//endregion
	
	
	
}
#endif