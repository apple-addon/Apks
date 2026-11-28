package p092e2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p113f2.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X1.n f57081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public X1.k f57082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public X1.m f57083c;

    public b() {
            r2 = this;
            r2.<init>()
            X1.n r0 = new X1.n
            r0.<init>()
            r1 = 0
            r0.f25474k = r1
            r2.f57081a = r0
            r2.f57083c = r0
            return
    }

    @Override // p113f2.p
    public final float a() {
            r0 = this;
            X1.m r0 = r0.f57083c
            float r0 = r0.a()
            return r0
    }

    public final void b(float r2, float r3, float r4, float r5, float r6, float r7) {
            r1 = this;
            r0 = r1
            X1.n r1 = r0.f57081a
            r0.f57083c = r1
            r1.l = r2
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 <= 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            r1.f25474k = r0
            if (r0 == 0) goto L1d
            r0 = r2
            float r2 = -r4
            float r3 = r0 - r3
            r4 = r6
            r6 = r5
            r5 = r7
            r1.d(r2, r3, r4, r5, r6)
            return
        L1d:
            r0 = r2
            r2 = r4
            r4 = r6
            r6 = r5
            r5 = r7
            float r3 = r3 - r0
            r1.d(r2, r3, r4, r5, r6)
            return
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float r1) {
            r0 = this;
            X1.m r0 = r0.f57083c
            float r0 = r0.getInterpolation(r1)
            return r0
    }
}
