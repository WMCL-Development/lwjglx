package org.lwjgl.opengl;

public class GLContext {

    private static ContextCapabilities contextCapabilities = new ContextCapabilities();
    private static Object copiedFrom = contextCapabilities.cap;

    public static ContextCapabilities getCapabilities() {
        Object current = null;
        try {
            current = org.lwjgl.opengl.GL.getCapabilities();
        } catch (Throwable ignored) {
            // LWJGL3 capabilities are not created yet (no GL context current,
            // or Display.create() has not run): keep the existing snapshot.
        }
        if (current != null && current != copiedFrom) {
            // A new LWJGL3 GLCapabilities instance appeared (GL.createCapabilities
            // in Display.create, or a context switch): rebuild the LWJGL2-style
            // snapshot so Minecraft reads fresh, GLES-corrected flags.
            contextCapabilities = new ContextCapabilities();
            copiedFrom = contextCapabilities.cap;
        }
        return contextCapabilities;
    }
}
