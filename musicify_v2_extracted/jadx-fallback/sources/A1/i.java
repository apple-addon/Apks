package A1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i {
    public static /* bridge */ /* synthetic */ android.graphics.RenderEffect a(android.graphics.BlendModeColorFilter r0, android.graphics.RenderEffect r1) {
            android.graphics.RenderEffect r0 = android.graphics.RenderEffect.createColorFilterEffect(r0, r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.media.AudioDescriptor b(java.lang.Object r0) {
            android.media.AudioDescriptor r0 = (android.media.AudioDescriptor) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.RoundedCorner c(android.view.WindowInsets r1) {
            r0 = 1
            android.view.RoundedCorner r1 = r1.getRoundedCorner(r0)
            return r1
    }

    public static /* bridge */ /* synthetic */ android.view.Surface d(android.view.ScrollCaptureSession r0) {
            android.view.Surface r0 = r0.getSurface()
            return r0
    }

    public static /* bridge */ /* synthetic */ void e(android.graphics.Canvas r0, android.graphics.NinePatch r1, android.graphics.Rect r2, android.graphics.Paint r3) {
            r0.drawPatch(r1, r2, r3)
            return
    }

    public static /* bridge */ /* synthetic */ void f(android.media.metrics.PlaybackMetrics.Builder r0, int r1) {
            r0.setAudioUnderrunCount(r1)
            return
    }
}
