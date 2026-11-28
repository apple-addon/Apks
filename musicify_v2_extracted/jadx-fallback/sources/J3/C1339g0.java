package J3;

/* JADX INFO: renamed from: J3.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1339g0 {
    public static /* bridge */ /* synthetic */ android.graphics.RenderEffect a(float r0, float r1, android.graphics.RenderEffect r2) {
            android.graphics.RenderEffect r0 = android.graphics.RenderEffect.createOffsetEffect(r0, r1, r2)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.media.metrics.PlaybackErrorEvent.Builder b(android.media.metrics.PlaybackErrorEvent.Builder r0, int r1) {
            android.media.metrics.PlaybackErrorEvent$Builder r0 = r0.setSubErrorCode(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ int[] c(android.media.AudioProfile r0) {
            int[] r0 = r0.getChannelMasks()
            return r0
    }
}
