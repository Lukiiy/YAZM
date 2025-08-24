package me.lukiiy.yazm.mixin;

import me.lukiiy.yazm.YAZM;
import net.minecraft.client.Minecraft;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;
import java.util.Arrays;

@Mixin(GameOptions.class)
public class SettingsMixin {
    @Shadow public KeyBinding[] allKeys;

    @Inject(method = "<init>(Lnet/minecraft/client/Minecraft;Ljava/io/File;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/GameOptions;load()V"))
    private void yazm$addKey(Minecraft mc, File file, CallbackInfo ci) {
        allKeys = Arrays.copyOf(allKeys, allKeys.length + 1);
        allKeys[allKeys.length - 1] = YAZM.zoomKey;
    }
}
