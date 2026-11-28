package Xe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.view.animation.LinearInterpolator f26355a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p293o3.b f26356b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p293o3.a f26357c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p293o3.c f26358d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final android.view.animation.DecelerateInterpolator f26359e = null;

    static {
            android.view.animation.LinearInterpolator r0 = new android.view.animation.LinearInterpolator
            r0.<init>()
            Xe.b.f26355a = r0
            o3.b r0 = new o3.b
            r0.<init>()
            Xe.b.f26356b = r0
            o3.a r0 = new o3.a
            float[] r1 = p293o3.a.f66830c
            r0.<init>(r1)
            Xe.b.f26357c = r0
            o3.c r0 = new o3.c
            float[] r1 = p293o3.c.f66832c
            r0.<init>(r1)
            Xe.b.f26358d = r0
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>()
            Xe.b.f26359e = r0
            return
    }

    public static float a(float r0, float r1, float r2) {
            float r0 = I6.P.a(r1, r0, r2, r0)
            return r0
    }

    public static float b(float r1, float r2, float r3, float r4, float r5) {
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L5
            return r1
        L5:
            int r0 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r0 < 0) goto La
            return r2
        La:
            float r5 = r5 - r3
            float r4 = r4 - r3
            float r5 = r5 / r4
            float r1 = a(r1, r2, r5)
            return r1
    }

    public static int c(float r0, int r1, int r2) {
            int r2 = r2 - r1
            float r2 = (float) r2
            float r0 = r0 * r2
            int r0 = java.lang.Math.round(r0)
            int r0 = r0 + r1
            return r0
    }
}
