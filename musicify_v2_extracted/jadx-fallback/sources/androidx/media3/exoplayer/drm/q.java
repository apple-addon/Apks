package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements H3.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f31956c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.UUID f31957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f31958b;

    static {
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = android.os.Build.MANUFACTURER
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1e
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r1 = "AFTM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L1c
            java.lang.String r1 = "AFTB"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1e
        L1c:
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            androidx.media3.exoplayer.drm.q.f31956c = r0
            return
    }

    public q(java.util.UUID r1, byte[] r2) {
            r0 = this;
            r0.<init>()
            r0.f31957a = r1
            r0.f31958b = r2
            return
    }
}
