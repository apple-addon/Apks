package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z0 extends fk.f0<p020ai.C, p020ai.D, fk.y0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fk.z0 f58382c = null;

    static {
            fk.z0 r0 = new fk.z0
            fk.A0 r1 = fk.A0.f58258a
            r0.<init>(r1)
            fk.z0.f58382c = r0
            return
    }

    @Override // fk.AbstractC4955a
    public final int d(java.lang.Object r1) {
            r0 = this;
            ai.D r1 = (p020ai.D) r1
            short[] r0 = r1.f29094a
            java.lang.String r1 = "$this$collectionSize"
            kotlin.jvm.internal.l.g(r0, r1)
            int r0 = r0.length
            return r0
    }

    @Override // fk.AbstractC4973p, fk.AbstractC4955a
    public final void f(ek.a r2, int r3, java.lang.Object r4) {
            r1 = this;
            fk.y0 r4 = (fk.y0) r4
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r4, r0)
            fk.e0 r1 = r1.f58313b
            ek.c r1 = r2.R(r1, r3)
            short r1 = r1.U()
            fk.d0.c(r4)
            short[] r2 = r4.f58378a
            int r3 = r4.f58379b
            int r0 = r3 + 1
            r4.f58379b = r0
            r2[r3] = r1
            return
    }

    @Override // fk.AbstractC4955a
    public final java.lang.Object g(java.lang.Object r1) {
            r0 = this;
            ai.D r1 = (p020ai.D) r1
            short[] r0 = r1.f29094a
            java.lang.String r1 = "$this$toBuilder"
            kotlin.jvm.internal.l.g(r0, r1)
            fk.y0 r1 = new fk.y0
            r1.<init>()
            r1.f58378a = r0
            int r0 = r0.length
            r1.f58379b = r0
            r0 = 10
            r1.b(r0)
            return r1
    }

    @Override // fk.f0
    public final p020ai.D j() {
            r1 = this;
            r1 = 0
            short[] r1 = new short[r1]
            ai.D r0 = new ai.D
            r0.<init>(r1)
            return r0
    }

    @Override // fk.f0
    public final void k(ek.b r4, p020ai.D r5, int r6) {
            r3 = this;
            ai.D r5 = (p020ai.D) r5
            short[] r5 = r5.f29094a
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
        La:
            if (r0 >= r6) goto L1a
            fk.e0 r1 = r3.f58313b
            ek.d r1 = r4.o0(r1, r0)
            short r2 = r5[r0]
            r1.f0(r2)
            int r0 = r0 + 1
            goto La
        L1a:
            return
    }
}
