package net.ueccheeemob.entity.client;

import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.ueccheeemob.Entitymod;
import net.ueccheeemob.entity.custom.TigerEntity;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class TigerModel extends GeoModel<TigerEntity> {

    @Override
    public Identifier getModelResource(TigerEntity tigerEntity) {
        return new Identifier(Entitymod.MOD_ID,"geo/tiger.geo.json");
    }

    @Override
    public Identifier getTextureResource(TigerEntity tigerEntity) {
        return new Identifier(Entitymod.MOD_ID,"textures/tiger.png");
    }

    @Override
    public Identifier getAnimationResource(TigerEntity tigerEntity) {
        return new Identifier(Entitymod.MOD_ID,"animations/tiger.animation.json");
    }
    @Override
    public void setCustomAnimations(TigerEntity animatable, long instanceId, AnimationState<TigerEntity> animationState) {
        CoreGeoBone head = getAnimationProcessor().getBone("head");

        if (head != null) {
            EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            head.setRotX(entityData.headPitch() * MathHelper.RADIANS_PER_DEGREE);
            head.setRotY(entityData.netHeadYaw() * MathHelper.RADIANS_PER_DEGREE);
        }
    }
}
