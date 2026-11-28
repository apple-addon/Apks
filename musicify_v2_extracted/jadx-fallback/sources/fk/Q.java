package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q extends fk.f0<java.lang.Long, long[], fk.P> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fk.Q f58279c = null;

    static {
            fk.Q r0 = new fk.Q
            fk.S r1 = fk.S.f58280a
            r0.<init>(r1)
            fk.Q.f58279c = r0
            return
    }

    @Override // fk.AbstractC4955a
    public final int d(java.lang.Object r1) {
            r0 = this;
            long[] r1 = (long[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.length
            return r0
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a r3, int r4, java.lang.Object r5) {
            r2 = this;
            fk.P r5 = (fk.P) r5
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r5, r0)
            fk.e0 r2 = r2.f58313b
            long r2 = r3.C0(r2, r4)
            fk.d0.c(r5)
            long[] r4 = r5.f58277a
            int r0 = r5.f58278b
            int r1 = r0 + 1
            r5.f58278b = r1
            r4[r0] = r2
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object g(java.lang.Object r1) {
            r0 = this;
            long[] r1 = (long[]) r1
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            fk.P r0 = new fk.P
            r0.<init>()
            r0.f58277a = r1
            int r1 = r1.length
            r0.f58278b = r1
            r1 = 10
            r0.b(r1)
            return r0
    }

    @Override // fk.f0
    public final long[] j() {
            r0 = this;
            r0 = 0
            long[] r0 = new long[r0]
            return r0
    }

    @Override // fk.f0
    public final void k(ek.b r5, long[] r6, int r7) {
            r4 = this;
            long[] r6 = (long[]) r6
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 0
        Ld:
            if (r0 >= r7) goto L19
            r1 = r6[r0]
            fk.e0 r3 = r4.f58313b
            r5.S(r3, r0, r1)
            int r0 = r0 + 1
            goto Ld
        L19:
            return
    }
}
