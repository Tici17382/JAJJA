package cl.bernimod.client;

import cl.bernimod.BerniMod;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

public class JugadorRenderer<T extends Mob> extends HumanoidMobRenderer<T, PlayerModel<T>> {
    private final ResourceLocation textura;

    public JugadorRenderer(EntityRendererProvider.Context ctx, String nombre) {
        super(ctx, new PlayerModel<>(ctx.bakeLayer(ModelLayers.PLAYER), false), 0.5f);
        textura = BerniMod.id("textures/entity/" + nombre + ".png");
    }

    @Override
    public ResourceLocation getTextureLocation(T entidad) {
        return textura;
    }
}
