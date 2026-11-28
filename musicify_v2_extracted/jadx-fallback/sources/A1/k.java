package A1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k {
    public static /* bridge */ /* synthetic */ int a(android.util.SparseArray r0) {
            int r0 = r0.contentHashCode()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.RenderEffect b(android.graphics.RenderEffect r0, android.graphics.RenderEffect r1) {
            android.graphics.RenderEffect r0 = android.graphics.RenderEffect.createChainEffect(r0, r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.String c(android.media.metrics.LogSessionId r0) {
            java.lang.String r0 = r0.getStringId()
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(android.graphics.Canvas r0, android.graphics.NinePatch r1, android.graphics.RectF r2, android.graphics.Paint r3) {
            r0.drawPatch(r1, r2, r3)
            return
    }

    public static /* bridge */ /* synthetic */ void e(android.media.metrics.PlaybackMetrics.Builder r0, int r1) {
            r0.setVideoFramesPlayed(r1)
            return
    }

    public static /* bridge */ /* synthetic */ byte[] f(android.media.AudioDescriptor r0) {
            byte[] r0 = r0.getDescriptor()
            return r0
    }
}
