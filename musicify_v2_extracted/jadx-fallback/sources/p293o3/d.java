package p293o3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements android.view.animation.Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f66833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f66834b;

    public d(float[] r2) {
            r1 = this;
            r1.<init>()
            r1.f66833a = r2
            int r2 = r2.length
            int r2 = r2 + (-1)
            float r2 = (float) r2
            r0 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 / r2
            r1.f66834b = r0
            return
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float r4) {
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 < 0) goto L7
            return r0
        L7:
            r0 = 0
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 > 0) goto Ld
            return r0
        Ld:
            float[] r0 = r3.f66833a
            int r1 = r0.length
            int r1 = r1 + (-1)
            float r1 = (float) r1
            float r1 = r1 * r4
            int r1 = (int) r1
            int r2 = r0.length
            int r2 = r2 + (-2)
            int r1 = java.lang.Math.min(r1, r2)
            float r2 = (float) r1
            float r3 = r3.f66834b
            float r2 = r2 * r3
            float r4 = r4 - r2
            float r4 = r4 / r3
            r3 = r0[r1]
            int r1 = r1 + 1
            r0 = r0[r1]
            float r3 = I6.P.a(r0, r3, r4, r3)
            return r3
    }
}
