package me.lukiiy.yazm.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import me.lukiiy.yazm.YAZM;
import net.minecraft.class_555;
import org.lwjgl.input.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_555.class)
public class EntityRendererMixin {
    @Unique private float fovMult = 1;
    @Unique private float fovVelocity = 0;
    @Unique private long lastTime = -1;

    @ModifyReturnValue(method = "method_1848(F)F", at = @At("RETURN"))
    private float yazm$fov(float originalFov) {
        if (YAZM.minecraft.currentScreen != null) return originalFov;

        boolean zoom = Keyboard.isKeyDown(YAZM.zoomKey.code);
        if (!zoom) {
            YAZM.scrollZoom = 0;
            if (fovMult == 1) return originalFov;
        }

        float target = zoom ? YAZM.clamp(YAZM.zoom + YAZM.scrollZoom, YAZM.minZoom, YAZM.maxZoom) : 1;

        fovMult = smooth(fovMult, target);
        return originalFov * fovMult;
    }

    @Unique
    private float getDelta() {
        long now = System.currentTimeMillis();

        if (lastTime < 0) {
            lastTime = now;
            return 0f;
        }

        float dt = (now - lastTime) * 0.001f;
        lastTime = now;

        return dt;
    }

    @Unique
    private float smooth(float current, float target) {
        if (YAZM.smooth == 0) return target;

        float dt = getDelta();
        float strength = 30 * YAZM.smooth;
        float dampFactor = strength * dt;
        float decay = 1 / (1 + dampFactor * (1 + dampFactor * (.5f + .23f * dampFactor)));
        float diff = current - target;
        float vel = (fovVelocity + strength * diff) * dt;

        fovVelocity = (fovVelocity - strength * vel) * decay;
        return target + (diff + vel) * decay;
    }
}
