package xk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends wk.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f84148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f84149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f84150d;

    public e(wk.I r1, long r2, boolean r4) {
            r0 = this;
            r0.<init>(r1)
            r0.f84148b = r2
            r0.f84149c = r4
            return
    }

    @Override // wk.n, wk.I
    public final long m0(wk.C6716f r10, long r11) {
            r9 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r10, r0)
            long r0 = r9.f84150d
            long r2 = r9.f84148b
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = -1
            r7 = 0
            if (r4 <= 0) goto L13
            r11 = r7
            goto L22
        L13:
            boolean r4 = r9.f84149c
            if (r4 == 0) goto L22
            long r0 = r2 - r0
            int r4 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r4 != 0) goto L1e
            return r5
        L1e:
            long r11 = java.lang.Math.min(r11, r0)
        L22:
            long r11 = super.m0(r10, r11)
            int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r0 == 0) goto L2f
            long r4 = r9.f84150d
            long r4 = r4 + r11
            r9.f84150d = r4
        L2f:
            long r4 = r9.f84150d
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 >= 0) goto L37
            if (r0 == 0) goto L39
        L37:
            if (r1 <= 0) goto L68
        L39:
            int r11 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r11 <= 0) goto L51
            if (r1 <= 0) goto L51
            long r11 = r10.f82414b
            long r4 = r4 - r2
            long r11 = r11 - r4
            wk.f r0 = new wk.f
            r0.<init>()
            r0.f0(r10)
            r10.a0(r0, r11)
            r0.a()
        L51:
            java.io.IOException r10 = new java.io.IOException
            java.lang.String r11 = "expected "
            java.lang.String r12 = " bytes but got "
            java.lang.StringBuilder r11 = H.C1151a.g(r2, r11, r12)
            long r0 = r9.f84150d
            r11.append(r0)
            java.lang.String r9 = r11.toString()
            r10.<init>(r9)
            throw r10
        L68:
            return r11
    }
}
