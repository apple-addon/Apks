package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 extends fk.f0<java.lang.Short, short[], fk.l0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fk.m0 f58334c = null;

    static {
            fk.m0 r0 = new fk.m0
            fk.n0 r1 = fk.n0.f58336a
            r0.<init>(r1)
            fk.m0.f58334c = r0
            return
    }

    @Override // fk.AbstractC4955a
    public final int d(java.lang.Object r1) {
            r0 = this;
            short[] r1 = (short[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            return r0
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a r2, int r3, java.lang.Object r4) {
            r1 = this;
            fk.l0 r4 = (fk.l0) r4
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r4, r0)
            fk.e0 r1 = r1.f58313b
            short r1 = r2.g0(r1, r3)
            fk.d0.c(r4)
            short[] r2 = r4.f58330a
            int r3 = r4.f58331b
            int r0 = r3 + 1
            r4.f58331b = r0
            r2[r3] = r1
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object g(java.lang.Object r1) {
            r0 = this;
            short[] r1 = (short[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            fk.l0 r0 = new fk.l0
            r0.<init>()
            r0.f58330a = r1
            int r1 = r1.length
            r0.f58331b = r1
            r1 = 10
            r0.b(r1)
            return r0
    }

    @Override // fk.f0
    public final short[] j() {
            r0 = this;
            r0 = 0
            short[] r0 = new short[r0]
            return r0
    }

    @Override // fk.f0
    public final void k(ek.b r4, short[] r5, int r6) {
            r3 = this;
            short[] r5 = (short[]) r5
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 0
        Ld:
            if (r0 >= r6) goto L19
            short r1 = r5[r0]
            fk.e0 r2 = r3.f58313b
            r4.L(r2, r0, r1)
            int r0 = r0 + 1
            goto Ld
        L19:
            return
    }
}
