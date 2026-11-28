package fk;

/* JADX INFO: renamed from: fk.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4980x extends fk.C4958b0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dk.i.b f58371m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p020ai.t f58372n;

    public C4980x(java.lang.String r2, int r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0, r3)
            dk.i$b r0 = dk.i.b.f56975a
            r1.f58371m = r0
            fk.w r0 = new fk.w
            r0.<init>(r3, r2, r1)
            ai.t r2 = p020ai.l.b(r0)
            r1.f58372n = r2
            return
    }

    @Override // fk.C4958b0
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L33
        L3:
            if (r3 != 0) goto L6
            goto L31
        L6:
            boolean r0 = r3 instanceof p088dk.e
            if (r0 != 0) goto Lb
            goto L31
        Lb:
            dk.e r3 = (p088dk.e) r3
            dk.i r0 = r3.getKind()
            dk.i$b r1 = dk.i.b.f56975a
            if (r0 == r1) goto L16
            goto L31
        L16:
            java.lang.String r0 = r3.h()
            java.lang.String r1 = r2.f58297a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L23
            goto L31
        L23:
            java.util.Set r2 = fk.C4956a0.a(r2)
            java.util.Set r3 = fk.C4956a0.a(r3)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L33
        L31:
            r2 = 0
            return r2
        L33:
            r2 = 1
            return r2
    }

    @Override // fk.C4958b0, p088dk.e
    public final p088dk.e g(int r1) {
            r0 = this;
            ai.t r0 = r0.f58372n
            java.lang.Object r0 = r0.getValue()
            dk.e[] r0 = (p088dk.e[]) r0
            r0 = r0[r1]
            return r0
    }

    @Override // fk.C4958b0, p088dk.e
    public final p088dk.i getKind() {
            r0 = this;
            dk.i$b r0 = r0.f58371m
            return r0
    }

    @Override // fk.C4958b0
    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f58297a
            int r0 = r0.hashCode()
            dk.g r1 = new dk.g
            r1.<init>(r3)
            r3 = 1
        Lc:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L24
            java.lang.Object r2 = r1.next()
            int r3 = r3 * 31
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L21
            int r2 = r2.hashCode()
            goto L22
        L21:
            r2 = 0
        L22:
            int r3 = r3 + r2
            goto Lc
        L24:
            int r0 = r0 * 31
            int r0 = r0 + r3
            return r0
    }

    @Override // fk.C4958b0
    public final java.lang.String toString() {
            r6 = this;
            bi.B r0 = new bi.B
            r1 = 1
            r0.<init>(r6, r1)
            java.lang.String r6 = r6.f58297a
            java.lang.String r1 = "("
            java.lang.String r2 = r6.concat(r1)
            java.lang.String r3 = ")"
            r4 = 0
            java.lang.String r1 = ", "
            r5 = 56
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
