package dev.hariporter.chickenerf.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.hariporter.chickenerf.ChickenNerf;
import dev.hariporter.chickenerf.ChickenRules;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrownEgg;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ThrownEgg.class)
abstract class ThrownEggHatchingMixin {
    // Only replace the first vanilla hatch roll under the original server-side conditional. Particles and discard still execute normally.
    @WrapOperation(method="onHit(Lnet/minecraft/world/phys/HitResult;)V",require=1,allow=1,
            at=@At(value="INVOKE",target="Lnet/minecraft/util/RandomSource;nextInt(I)I",ordinal=0))
    private int chickenNerf$spawnOnceAsBoundedGeometric(RandomSource rng,int bound,Operation<Integer> vanilla){
        var egg=(ThrownEgg)(Object)this;
        if(!(egg.level() instanceof ServerLevel server)||bound!=8)return vanilla.call(rng,bound);
        int count=ChickenRules.hatch(ChickenNerf.AVERAGE_HATCHING.get(),rng::nextFloat);
        for(int i=0;i<count;i++){
            var chick=EntityType.CHICKEN.create(server);
            if(chick==null)break;
            chick.setAge(-24000);
            chick.moveTo(egg.getX(),egg.getY(),egg.getZ(),egg.getYRot(),0F);
            server.addFreshEntity(chick);
        }
        return 1;
    }
}
