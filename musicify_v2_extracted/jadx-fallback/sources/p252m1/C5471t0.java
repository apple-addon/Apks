package p252m1;

/* JADX INFO: renamed from: m1.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5471t0 extends O0.i.c implements p291o1.A {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p308oi.l<? super O1.l, kotlin.Unit> f65009L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f65010M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f65011Q;

    public C5471t0(p308oi.l<? super O1.l, kotlin.Unit> r7) {
            r6 = this;
            r6.<init>()
            r6.f65009L = r7
            r7 = 1
            r6.f65010M = r7
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            long r0 = (long) r7
            r7 = 32
            long r2 = r0 << r7
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            r6.f65011Q = r0
            return
    }

    @Override // p291o1.A
    public final void f(long r3) {
            r2 = this;
            long r0 = r2.f65011Q
            boolean r0 = O1.l.b(r0, r3)
            if (r0 != 0) goto L14
            oi.l<? super O1.l, kotlin.Unit> r0 = r2.f65009L
            O1.l r1 = new O1.l
            r1.<init>(r3)
            r0.invoke(r1)
            r2.f65011Q = r3
        L14:
            return
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            boolean r0 = r0.f65010M
            return r0
    }
}
