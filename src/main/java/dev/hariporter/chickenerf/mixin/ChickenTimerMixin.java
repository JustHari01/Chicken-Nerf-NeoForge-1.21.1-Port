package dev.hariporter.chickenerf.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.animal.Chicken;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Chicken.class)
abstract class ChickenTimerMixin {
    // This call is unique in aiStep and only gates the vanilla egg countdown. Neither the world side nor jockey data is changed.
    @ModifyExpressionValue(method="aiStep()V",at=@At(value="INVOKE",target="Lnet/minecraft/world/entity/animal/Chicken;isChickenJockey()Z"),
            allow=1,require=1)
    private boolean chickenNerf$skipTimedEggOnly(boolean vanilla){return true;}
}
