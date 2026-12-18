package dev.hariporter.chickenerf.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.hariporter.chickenerf.ChickenNerf;
import dev.hariporter.chickenerf.ChickenRules;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Animal.class)
abstract class AnimalBreedingMixin {
    // Vanilla and NeoForge already finalized a genuine, non-cancelled breeding and XP before this call.
    @WrapWithCondition(method="spawnChildFromBreeding(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/animal/Animal;)V",
            at=@At(value="INVOKE",target="Lnet/minecraft/server/level/ServerLevel;addFreshEntityWithPassengers(Lnet/minecraft/world/entity/Entity;)V"),
            require=1,allow=1)
    private boolean chickenNerf$layEggForVanillaChicken(ServerLevel level,Entity baby) {
        var hen=(Animal)(Object)this;
        if(hen.getType()!=EntityType.CHICKEN||baby.getType()!=EntityType.CHICKEN) return true;
        var rng=hen.getRandom();
        hen.playSound(SoundEvents.CHICKEN_EGG,1.0F,(rng.nextFloat()-rng.nextFloat())*.2F+1.0F);
        int lo=ChickenRules.lowEggs(ChickenNerf.MIN_EGGS.get(),ChickenNerf.MAX_EGGS.get());
        int hi=ChickenRules.highEggs(ChickenNerf.MIN_EGGS.get(),ChickenNerf.MAX_EGGS.get());
        int count=lo+rng.nextInt(hi-lo+1);
        if(count>0)hen.spawnAtLocation(new ItemStack(Items.EGG,count));
        return false;
    }
}
