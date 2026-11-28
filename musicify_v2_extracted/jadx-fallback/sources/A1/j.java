package A1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j {
    public static /* bridge */ /* synthetic */ int a(android.media.AudioDescriptor r0) {
            int r0 = r0.getStandard()
            return r0
    }

    public static /* bridge */ /* synthetic */ int b(android.view.RoundedCorner r0) {
            int r0 = r0.getRadius()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.RenderEffect c(android.graphics.RenderEffect r1, android.graphics.RenderEffect r2) {
            android.graphics.BlendMode r0 = android.graphics.BlendMode.SRC_IN
            android.graphics.RenderEffect r1 = android.graphics.RenderEffect.createBlendModeEffect(r1, r2, r0)
            return r1
    }

    public static /* bridge */ /* synthetic */ void d(android.graphics.Canvas r0, int[] r1, int r2, float[] r3, int r4, int r5, android.graphics.fonts.Font r6, android.graphics.Paint r7) {
            r0.drawGlyphs(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* bridge */ /* synthetic */ void e(android.media.metrics.PlaybackMetrics.Builder r0, int r1) {
            r0.setVideoFramesDropped(r1)
            return
    }
}
