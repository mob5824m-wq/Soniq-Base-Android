package com.soniq.base.ui;

import org.junit.Assert;
import org.junit.Test;

/** Verifies opaque background blending used by full-screen overlay sheets. */
public class ThemeTest {

    @Test
    public void blendOverBgProducesFullyOpaqueColor() {
        Theme.reset();
        int blended = Theme.blendOverBg(Theme.ACCENT, 0x38);
        Assert.assertEquals(0xFF000000, blended & 0xFF000000);
        // Red channel should sit strictly between BG (0x0B) and ACCENT (0xFF).
        int r = (blended >> 16) & 0xFF;
        Assert.assertTrue(r > 0x0B && r < 0xFF);
    }

    @Test
    public void blendOverBgRespectsZeroAndFullAlphaEndpoints() {
        Theme.reset();
        Assert.assertEquals(Theme.BG, Theme.blendOverBg(Theme.ACCENT, 0));
        Assert.assertEquals(Theme.BG, Theme.blendOverBg(Theme.ACCENT, -10));
        Assert.assertEquals(0xFF000000 | (Theme.ACCENT & 0x00FFFFFF),
                Theme.blendOverBg(Theme.ACCENT, 255));
        Assert.assertEquals(0xFF000000 | (Theme.ACCENT & 0x00FFFFFF),
                Theme.blendOverBg(Theme.ACCENT, 400));
    }
}
