package ru.wilyfox.trajectory.compat;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Overlay;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Version seam for the screen, the loading overlay and the overlay message: 26.2 moved them from {@code Minecraft} and
 * {@code Gui} into {@code Gui} and its {@code Hud}. Client thread.
 */
public final class Screens {
  private Screens() {}

  /** The open screen, or {@code null} in game. */
  public static Screen current(Minecraft minecraft) {
    //? if >=26.2 {
    return minecraft.gui.screen();
    //?} else {
    /*return minecraft.screen;
    *///?}
  }

  /** Opens {@code screen}, or closes the open one when {@code null}. */
  public static void open(Minecraft minecraft, Screen screen) {
    //? if >=26.2 {
    minecraft.gui.setScreen(screen);
    //?} else {
    /*minecraft.setScreen(screen);
    *///?}
  }

  /** Shows {@code message} above the hotbar. */
  public static void overlayMessage(Minecraft minecraft, Component message) {
    //? if >=26.2 {
    minecraft.gui.hud.setOverlayMessage(message, false);
    //?} else {
    /*minecraft.gui.setOverlayMessage(message, false);
    *///?}
  }

  /** The loading overlay, or {@code null} when none is shown. */
  public static Overlay loadingOverlay(Minecraft minecraft) {
    //? if >=26.2 {
    return minecraft.gui.overlay();
    //?} else {
    /*return minecraft.getOverlay();
    *///?}
  }

  /** 26.4 carries the mouse and frame time on the extractor. Draw our panel before vanilla widgets. */
  public abstract static class Panel extends Screen {
    protected Panel(Component title) {
      super(title);
    }

    protected abstract void drawPanel(GuiGraphicsExtractor g, int mx, int my, float delta);

    //? if >=26.4 {
    /*@Override
    public final void extractRenderState(GuiGraphicsExtractor g) {
      drawPanel(g, g.mouseX(), g.mouseY(), g.partialTicks());
      super.extractRenderState(g);
    }

    @Override
    public final void extractBackground(GuiGraphicsExtractor g) {}

    protected final void panorama(GuiGraphicsExtractor g, float delta) {
      extractPanorama(g);
    }
    *///?} else {
    @Override
    public final void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float delta) {
      drawPanel(g, mx, my, delta);
      super.extractRenderState(g, mx, my, delta);
    }

    @Override
    public final void extractBackground(GuiGraphicsExtractor g, int mx, int my, float delta) {}

    protected final void panorama(GuiGraphicsExtractor g, float delta) {
      extractPanorama(g, delta);
    }
    //?}
  }

  /** Custom button contents and manually clipped rows share the same extraction API. */
  public abstract static class PanelButton extends Button {
    protected PanelButton(int x, int y, int width, int height, Component label, OnPress action) {
      super(x, y, width, height, label, action, java.util.function.Supplier::get);
    }

    protected abstract void drawContents(GuiGraphicsExtractor g, int mx, int my);

    @Override
    //? if >=26.4 {
    /*protected final void extractContents(GuiGraphicsExtractor g) {
      drawContents(g, g.mouseX(), g.mouseY());
    }
    *///?} else {
    protected final void extractContents(GuiGraphicsExtractor g, int mx, int my, float delta) {
      drawContents(g, mx, my);
    }
    //?}

    public final void drawRow(GuiGraphicsExtractor g, int mx, int my, float delta) {
      //? if >=26.4 {
      /*extractRenderState(g);
      *///?} else {
      extractRenderState(g, mx, my, delta);
      //?}
    }
  }
}
