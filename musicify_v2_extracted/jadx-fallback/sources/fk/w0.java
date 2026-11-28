package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 extends fk.f0<p020ai.z, p020ai.A, fk.v0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fk.w0 f58370c = null;

    static {
            fk.w0 r0 = new fk.w0
            fk.x0 r1 = fk.x0.f58373a
            r0.<init>(r1)
            fk.w0.f58370c = r0
            return
    }

    @Override // fk.AbstractC4955a
    public final int d(java.lang.Object r1) {
            r0 = this;
            ai.A r1 = (p020ai.A) r1
            long[] r0 = r1.f29089a
            java.lang.String r1 = "$this$collectionSize"
            kotlin.jvm.internal.l.g(r0, r1)
            int r0 = r0.length
            return r0
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a r3, int r4, java.lang.Object r5) {
            r2 = this;
            fk.v0 r5 = (fk.v0) r5
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r5, r0)
            fk.e0 r2 = r2.f58313b
            ek.c r2 = r3.R(r2, r4)
            long r2 = r2.I()
            fk.d0.c(r5)
            long[] r4 = r5.f58365a
            int r0 = r5.f58366b
            int r1 = r0 + 1
            r5.f58366b = r1
            r4[r0] = r2
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object g(java.lang.Object r1) {
            r0 = this;
            ai.A r1 = (p020ai.A) r1
            long[] r0 = r1.f29089a
            java.lang.String r1 = "$this$toBuilder"
            kotlin.jvm.internal.l.g(r0, r1)
            fk.v0 r1 = new fk.v0
            r1.<init>()
            r1.f58365a = r0
            int r0 = r0.length
            r1.f58366b = r0
            r0 = 10
            r1.b(r0)
            return r1
    }

    @Override // fk.f0
    public final p020ai.A j() {
            r1 = this;
            r1 = 0
            long[] r1 = new long[r1]
            ai.A r0 = new ai.A
            r0.<init>(r1)
            return r0
    }

    @Override // fk.f0
    public final void k(ek.b r5, p020ai.A r6, int r7) {
            r4 = this;
            ai.A r6 = (p020ai.A) r6
            long[] r6 = r6.f29089a
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 0
        La:
            if (r0 >= r7) goto L1a
            fk.e0 r1 = r4.f58313b
            ek.d r1 = r5.o0(r1, r0)
            r2 = r6[r0]
            r1.T(r2)
            int r0 = r0 + 1
            goto La
        L1a:
            return
    }
}
