package com.finxd.floatingitems.mixin;

import com.finxd.floatingitems.Config;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)

public abstract class ItemEntityMixin extends Entity {

    public ItemEntityMixin(EntityType<?> p_19870_, Level p_19871_) {
        super(p_19870_, p_19871_);
    }

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    public void tick(CallbackInfo ci) {

        if (Config.ENABLE_MOD.get().equals(true)) {

            if (!this.isInWater() && !this.isInLava() && !this.isNoGravity()) {

                if (Config.ITEM_BEHAVIOUR.get().equals(0)) {
                    this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.04D, 0.0D));
                }
                else if (Config.ITEM_BEHAVIOUR.get().equals(1)) {
                    this.setDeltaMovement(this.getDeltaMovement().x, 0.04, this.getDeltaMovement().z);
                }
                else if (Config.ITEM_BEHAVIOUR.get().equals(2)) {
                    this.setDeltaMovement(0.0D, 0.04D, 0.0D);
                }
                else if (Config.ITEM_BEHAVIOUR.get().equals(3)) {
                    this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.041D, 0.0D));
                }
                else {
                    this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.08D, 0.0D));
                }
            }
        }
    }
}

