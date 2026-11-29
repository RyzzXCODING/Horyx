package com.seibel.distanthorizons.forge112.modCompat.gregtech;

import com.seibel.distanthorizons.forge112.mixins.client.gregtech.AccessorCableRenderer;
import gregtech.api.pipenet.tile.IPipeTile;
import gregtech.api.unification.material.properties.WireProperties;
import gregtech.client.renderer.pipe.CableRenderer;
import gregtech.common.pipelike.cable.BlockCable;
import gregtech.common.pipelike.cable.Insulation;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.tuple.Pair;

public class GregTech
{
	public static Integer getCableColor(Block block, int x, int y, int z)
	{
		BlockPos blockPos = new BlockPos(x, y, z);
		TileEntity tileEntity = Minecraft.getMinecraft().world.getChunk(blockPos).getTileEntityMap().get(blockPos);
		if (tileEntity == null)
		{
			return null;
		}
		
		IPipeTile<Insulation, WireProperties> pipe = ((BlockCable) block).getPipeTileEntity(tileEntity);
		Pair<TextureAtlasSprite, Integer> textureColorPair = CableRenderer.INSTANCE.getParticleTexture(pipe);
		
		return textureColorPair.getRight();
	}
	
	public static TextureAtlasSprite getCableWireTexture()
	{
		return ((AccessorCableRenderer) CableRenderer.INSTANCE).dh$getWireTexture();
	}
	
}