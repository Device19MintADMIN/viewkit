package dev.viewkit;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.function.Supplier;

public final class ViewKitScreen extends Screen {
    private int row;

    public ViewKitScreen() {
        super(Component.literal("ViewKit Settings"));
    }

    @Override
    protected void init() {
        row = 0;
        ViewKitConfig c = ViewKitConfig.I;

        add(() -> "Zoom: " + mode(c.zoomToggle), () -> c.zoomToggle = !c.zoomToggle);
        add(() -> "Freelook: " + mode(c.freelookToggle), () -> c.freelookToggle = !c.freelookToggle);
        add(() -> "Zoom level: " + c.zoomDivisor + "x",
                () -> c.zoomDivisor = next(c.zoomDivisor, 2.5, 4, 6, 10));
        add(() -> "Zoom scroll step: " + Math.round(c.scrollStep * 100) + "%",
                () -> c.scrollStep = next(c.scrollStep, 0.1, 0.2, 0.35, 0.5));
        add(() -> "Zoom smoothness: " + c.smoothSpeed,
                () -> c.smoothSpeed = next(c.smoothSpeed, 8, 14, 22, 40));
        add(() -> "Freecam speed: " + c.freecamSpeed + " blocks/s",
                () -> c.freecamSpeed = next(c.freecamSpeed, 5, 10, 20, 35));
        add(() -> "Freecam Ctrl boost: " + c.freecamBoostMultiplier + "x",
                () -> c.freecamBoostMultiplier = next(c.freecamBoostMultiplier, 2, 3, 5, 8));

        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose())
                .bounds(width / 2 - 100, 20 + row * 22 + 4, 200, 20).build());
    }

    private void add(Supplier<String> label, Runnable change) {
        addRenderableWidget(Button.builder(Component.literal(label.get()), b -> {
            change.run();
            ViewKitConfig.save();
            b.setMessage(Component.literal(label.get()));
        }).bounds(width / 2 - 100, 20 + row++ * 22, 200, 20).build());
    }

    private static String mode(boolean toggle) {
        return toggle ? "Toggle" : "Hold";
    }

    private static double next(double current, double... values) {
        for (double v : values) {
            if (v > current + 0.001) return v;
        }
        return values[0];
    }
}
