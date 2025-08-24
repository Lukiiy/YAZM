package me.lukiiy.yazm.mixin;

import me.lukiiy.yazm.YAZM;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Shadow public Screen currentScreen;
    @Unique private static final float STEP = .1f;

    @Inject(method = "init", at = @At("TAIL"))
    private void yazm$getMinecraft(CallbackInfo ci) {
        YAZM.minecraft = (Minecraft) (Object) this;
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void yazm$scroll(CallbackInfo ci) {
        if (!Keyboard.isKeyDown(YAZM.zoomKey.code) || !YAZM.canScroll || currentScreen != null) return;

        while (Mouse.next()) {
            int d = Mouse.getDWheel();
            if (d == 0) continue;

            YAZM.scrollZoom = YAZM.clamp(YAZM.scrollZoom - Math.signum(d) * STEP, -2, 2);
        }
    }
}
