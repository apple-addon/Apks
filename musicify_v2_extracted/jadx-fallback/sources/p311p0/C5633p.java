package p311p0;

/* JADX INFO: renamed from: p0.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5633p implements S1.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.c f67652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p311p0.r f67653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f67654c;

    public C5633p(O0.c r1, p311p0.r r2) {
            r0 = this;
            r0.<init>()
            r0.f67652a = r1
            r0.f67653b = r2
            r1 = 0
            r0.f67654c = r1
            return
    }

    @Override // S1.S
    public final long a(O1.k r7, long r8, O1.n r10, long r11) {
            r6 = this;
            p0.r r8 = r6.f67653b
            long r8 = r8.a()
            r0 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r0 = r0 & r8
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L16
            goto L18
        L16:
            long r8 = r6.f67654c
        L18:
            r6.f67654c = r8
            O0.c r0 = r6.f67652a
            r3 = 0
            r5 = r10
            r1 = r11
            long r10 = r0.a(r1, r3, r5)
            long r6 = r7.c()
            long r8 = E1.M.s(r8)
            long r6 = O1.j.d(r6, r8)
            long r6 = O1.j.d(r6, r10)
            return r6
    }
}
