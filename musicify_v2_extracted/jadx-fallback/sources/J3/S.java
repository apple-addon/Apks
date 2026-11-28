package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S {
    public static /* bridge */ /* synthetic */ android.graphics.RenderEffect a(float r1, float r2) {
            android.graphics.Shader$TileMode r0 = android.graphics.Shader.TileMode.CLAMP
            android.graphics.RenderEffect r1 = android.graphics.RenderEffect.createBlurEffect(r1, r2, r0)
            return r1
    }

    public static /* bridge */ /* synthetic */ void b(android.media.metrics.TrackChangeEvent.Builder r0, java.lang.String r1) {
            r0.setSampleMimeType(r1)
            return
    }
}
