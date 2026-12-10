package com.example.watermark;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public class WatermarkClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((ctx, tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.options.hudHidden) return;
            String text = "MyClient | " + mc.getCurrentFps() + " FPS";
            ctx.drawTextWithShadow(mc.textRenderer, text, 4, 4, 0xFF55FFFF);
        });
    }
}
