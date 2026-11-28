package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C implements Z3.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.C1006y f27957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.C1006y f27958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27959c;

    public C(long r7, long[] r9, long[] r10) {
            r6 = this;
            r6.<init>()
            int r0 = r9.length
            int r1 = r10.length
            r2 = 0
            r3 = 1
            if (r0 != r1) goto Lb
            r0 = r3
            goto Lc
        Lb:
            r0 = r2
        Lc:
            F3.m.n(r0)
            int r0 = r10.length
            if (r0 <= 0) goto L30
            r1 = r10[r2]
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 <= 0) goto L30
            C3.y r1 = new C3.y
            int r0 = r0 + r3
            r1.<init>(r0)
            r6.f27957a = r1
            C3.y r2 = new C3.y
            r2.<init>(r0)
            r6.f27958b = r2
            r1.a(r4)
            r2.a(r4)
            goto L3e
        L30:
            C3.y r1 = new C3.y
            r1.<init>(r0)
            r6.f27957a = r1
            C3.y r1 = new C3.y
            r1.<init>(r0)
            r6.f27958b = r1
        L3e:
            C3.y r0 = r6.f27957a
            r0.b(r9)
            C3.y r9 = r6.f27958b
            r9.b(r10)
            r6.f27959c = r7
            return
    }

    @Override // Z3.F
    public final long getDurationUs() {
            r2 = this;
            long r0 = r2.f27959c
            return r0
    }

    @Override // Z3.F
    public final Z3.F.a getSeekPoints(long r8) {
            r7 = this;
            C3.y r0 = r7.f27958b
            int r1 = r0.f1833a
            if (r1 != 0) goto Le
            Z3.F$a r7 = new Z3.F$a
            Z3.G r8 = Z3.G.f27979c
            r7.<init>(r8, r8)
            return r7
        Le:
            int r1 = C3.d0.c(r0, r8)
            Z3.G r2 = new Z3.G
            long r3 = r0.c(r1)
            C3.y r7 = r7.f27957a
            long r5 = r7.c(r1)
            r2.<init>(r3, r5)
            int r8 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r8 == 0) goto L41
            int r8 = r0.f1833a
            int r8 = r8 + (-1)
            if (r1 != r8) goto L2c
            goto L41
        L2c:
            Z3.G r8 = new Z3.G
            int r1 = r1 + 1
            long r3 = r0.c(r1)
            long r0 = r7.c(r1)
            r8.<init>(r3, r0)
            Z3.F$a r7 = new Z3.F$a
            r7.<init>(r2, r8)
            return r7
        L41:
            Z3.F$a r7 = new Z3.F$a
            r7.<init>(r2, r2)
            return r7
    }

    @Override // Z3.F
    public final boolean isSeekable() {
            r0 = this;
            C3.y r0 = r0.f27958b
            int r0 = r0.f1833a
            if (r0 <= 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }
}
