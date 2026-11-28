package J3;

/* JADX INFO: renamed from: J3.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1347k0 {
    public static /* bridge */ /* synthetic */ android.graphics.RenderEffect a(android.graphics.RenderEffect r1, android.graphics.RenderEffect r2) {
            android.graphics.BlendMode r0 = android.graphics.BlendMode.DST_ATOP
            android.graphics.RenderEffect r1 = android.graphics.RenderEffect.createBlendModeEffect(r1, r2, r0)
            return r1
    }

    public static /* bridge */ /* synthetic */ void b(android.media.metrics.PlaybackMetrics.Builder r0, long r1) {
            r0.setNetworkBytesRead(r1)
            return
    }
}
