package com.fix.grapplinchain.mixin;

import net.minecraftforge.client.event.RenderLevelStageEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.furtitwo.createstuffadditions.client.GrapplinChainRenderer", remap = false)
public class GrapplinChainRendererMixin {

    @Inject(method = "onRenderLevelStage", at = @At("HEAD"), cancellable = true)
    private void onRenderLevelStage(RenderLevelStageEvent event, CallbackInfo ci) {
        // Проверяем доступную память перед рендерингом цепей
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory();
        long freeMemory = runtime.freeMemory();
        long usedMemory = runtime.totalMemory() - freeMemory;
        
        // Если занято более 85% от максимума памяти — пропускаем рендеринг цепей
        if ((double) usedMemory / maxMemory > 0.85) {
            ci.cancel();
        }
    }
}
