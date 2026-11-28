package fk;

/* JADX INFO: renamed from: fk.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4975s extends fk.f0<java.lang.Double, double[], fk.r> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fk.C4975s f58350c = null;

    static {
            fk.s r0 = new fk.s
            fk.t r1 = fk.C4976t.f58353a
            r0.<init>(r1)
            fk.C4975s.f58350c = r0
            return
    }

    @Override // fk.AbstractC4955a
    public final int d(java.lang.Object r1) {
            r0 = this;
            double[] r1 = (double[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            return r0
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a r3, int r4, java.lang.Object r5) {
            r2 = this;
            fk.r r5 = (fk.r) r5
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r5, r0)
            fk.e0 r2 = r2.f58313b
            double r2 = r3.Q(r2, r4)
            fk.d0.c(r5)
            double[] r4 = r5.f58346a
            int r0 = r5.f58347b
            int r1 = r0 + 1
            r5.f58347b = r1
            r4[r0] = r2
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object g(java.lang.Object r1) {
            r0 = this;
            double[] r1 = (double[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            fk.r r0 = new fk.r
            r0.<init>()
            r0.f58346a = r1
            int r1 = r1.length
            r0.f58347b = r1
            r1 = 10
            r0.b(r1)
            return r0
    }

    @Override // fk.f0
    public final double[] j() {
            r0 = this;
            r0 = 0
            double[] r0 = new double[r0]
            return r0
    }

    @Override // fk.f0
    public final void k(ek.b r5, double[] r6, int r7) {
            r4 = this;
            double[] r6 = (double[]) r6
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 0
        Ld:
            if (r0 >= r7) goto L19
            r1 = r6[r0]
            fk.e0 r3 = r4.f58313b
            r5.N(r3, r0, r1)
            int r0 = r0 + 1
            goto Ld
        L19:
            return
    }
}
