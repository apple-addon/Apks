package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W {
    public static /* bridge */ /* synthetic */ android.graphics.RenderEffect a(android.graphics.BitmapShader r0) {
            android.graphics.RenderEffect r0 = android.graphics.RenderEffect.createShaderEffect(r0)
            return r0
    }

    public static /* bridge */ /* synthetic */ void b(android.media.metrics.PlaybackMetrics.Builder r0, long r1) {
            r0.setNetworkTransferDurationMillis(r1)
            return
    }

    public static /* bridge */ /* synthetic */ boolean c(android.util.SparseArray r0, android.util.SparseArray r1) {
            boolean r0 = r0.contentEquals(r1)
            return r0
    }
}
