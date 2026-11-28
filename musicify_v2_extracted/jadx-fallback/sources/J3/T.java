package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T {
    public static /* synthetic */ android.graphics.RadialGradient a(float r10, float r11, float r12, float r13, float r14, float r15, long[] r16, float[] r17) {
            android.graphics.Shader$TileMode r9 = android.graphics.Shader.TileMode.CLAMP
            android.graphics.RadialGradient r0 = new android.graphics.RadialGradient
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public static /* bridge */ /* synthetic */ void b(android.media.metrics.TrackChangeEvent.Builder r0, java.lang.String r1) {
            r0.setCodecName(r1)
            return
    }
}
