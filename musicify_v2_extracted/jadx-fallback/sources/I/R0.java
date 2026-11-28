package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0<T> implements I.A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.B f6671c;

    public R0() {
            r3 = this;
            r0 = 0
            r1 = 0
            r2 = 7
            r3.<init>(r0, r1, r2)
            return
    }

    public R0(int r1, int r2, I.B r3) {
            r0 = this;
            r0.<init>()
            r0.f6669a = r1
            r0.f6670b = r2
            r0.f6671c = r3
            return
    }

    public R0(int r2, I.B r3, int r4) {
            r1 = this;
            r0 = r4 & 1
            if (r0 == 0) goto L6
            r2 = 300(0x12c, float:4.2E-43)
        L6:
            r4 = r4 & 4
            if (r4 == 0) goto Lc
            I.w r3 = I.D.f6594a
        Lc:
            r4 = 0
            r1.<init>(r2, r4, r3)
            return
    }

    @Override // I.InterfaceC1249l
    public final I.j1 a(I.S0 r3) {
            r2 = this;
            I.w1 r3 = new I.w1
            int r0 = r2.f6669a
            int r1 = r2.f6670b
            I.B r2 = r2.f6671c
            r3.<init>(r0, r1, r2)
            return r3
    }

    @Override // I.A, I.InterfaceC1249l
    public final I.n1 a(I.S0 r3) {
            r2 = this;
            I.w1 r3 = new I.w1
            int r0 = r2.f6669a
            int r1 = r2.f6670b
            I.B r2 = r2.f6671c
            r3.<init>(r0, r1, r2)
            return r3
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof I.R0
            r1 = 0
            if (r0 == 0) goto L1f
            I.R0 r4 = (I.R0) r4
            int r0 = r4.f6669a
            int r2 = r3.f6669a
            if (r0 != r2) goto L1f
            int r0 = r4.f6670b
            int r2 = r3.f6670b
            if (r0 != r2) goto L1f
            I.B r4 = r4.f6671c
            I.B r3 = r3.f6671c
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
            if (r3 == 0) goto L1f
            r3 = 1
            return r3
        L1f:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f6669a
            int r0 = r0 * 31
            I.B r1 = r2.f6671c
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r2 = r2.f6670b
            int r1 = r1 + r2
            return r1
    }
}
