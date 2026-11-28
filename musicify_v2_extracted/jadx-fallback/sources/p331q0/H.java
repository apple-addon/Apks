package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements V0.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p331q0.I f68957a;

    public H(p331q0.I r1) {
            r0 = this;
            r0.<init>()
            r0.f68957a = r1
            return
    }

    @Override // V0.C
    public final long a() {
            r6 = this;
            q0.I r6 = r6.f68957a
            V0.C r0 = r6.f68966V
            long r0 = r0.a()
            r2 = 16
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lf
            return r0
        Lf:
            z0.T r0 = p331q0.C5780q0.f69255a
            java.lang.Object r0 = p291o1.C5567i.a(r6, r0)
            q0.p0 r0 = (p331q0.C5778p0) r0
            if (r0 == 0) goto L20
            long r0 = r0.f69254a
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L20
            return r0
        L20:
            z0.T r0 = p331q0.C5792x.f69329a
            java.lang.Object r0 = p291o1.C5567i.a(r6, r0)
            V0.y r0 = (V0.C2558y) r0
            long r0 = r0.f23313a
            z0.E1 r2 = p331q0.C5777p.f69253a
            java.lang.Object r6 = p291o1.C5567i.a(r6, r2)
            q0.o r6 = (p331q0.C5775o) r6
            boolean r6 = r6.d()
            float r2 = F3.m.D(r0)
            if (r6 != 0) goto L45
            double r2 = (double) r2
            r4 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto L45
            long r0 = V0.C2558y.f23307e
        L45:
            return r0
    }
}
