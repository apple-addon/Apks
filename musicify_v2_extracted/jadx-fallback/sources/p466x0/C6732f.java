package p466x0;

/* JADX INFO: renamed from: x0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6732f implements p466x0.InterfaceC6735g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.e.a f82609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O0.e.a f82610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82611c;

    public C6732f(O0.e.a r1, O0.e.a r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f82609a = r1
            r0.f82610b = r2
            r0.f82611c = r3
            return
    }

    @Override // p466x0.InterfaceC6735g0
    public final int a(O1.k r2, long r3, int r5, O1.n r6) {
            r1 = this;
            int r3 = r2.d()
            O0.e$a r4 = r1.f82610b
            r0 = 0
            int r3 = r4.a(r0, r3, r6)
            O0.e$a r4 = r1.f82609a
            int r4 = r4.a(r0, r5, r6)
            int r4 = -r4
            O1.n r5 = O1.n.Ltr
            int r1 = r1.f82611c
            if (r6 != r5) goto L19
            goto L1a
        L19:
            int r1 = -r1
        L1a:
            int r2 = r2.f14402a
            int r2 = r2 + r3
            int r2 = r2 + r4
            int r2 = r2 + r1
            return r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L28
        L3:
            boolean r0 = r3 instanceof p466x0.C6732f
            if (r0 != 0) goto L8
            goto L26
        L8:
            x0.f r3 = (p466x0.C6732f) r3
            O0.e$a r0 = r3.f82609a
            O0.e$a r1 = r2.f82609a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L26
        L15:
            O0.e$a r0 = r2.f82610b
            O0.e$a r1 = r3.f82610b
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L26
        L20:
            int r2 = r2.f82611c
            int r3 = r3.f82611c
            if (r2 == r3) goto L28
        L26:
            r2 = 0
            return r2
        L28:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            O0.e$a r0 = r3.f82609a
            float r0 = r0.f14357a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            O0.e$a r2 = r3.f82610b
            float r2 = r2.f14357a
            int r0 = F9.g.b(r2, r0, r1)
            int r3 = r3.f82611c
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Horizontal(menuAlignment="
            r0.<init>(r1)
            O0.e$a r1 = r2.f82609a
            r0.append(r1)
            java.lang.String r1 = ", anchorAlignment="
            r0.append(r1)
            O0.e$a r1 = r2.f82610b
            r0.append(r1)
            java.lang.String r1 = ", offset="
            r0.append(r1)
            int r2 = r2.f82611c
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
