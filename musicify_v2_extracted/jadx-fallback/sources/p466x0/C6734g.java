package p466x0;

/* JADX INFO: renamed from: x0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6734g implements p466x0.InterfaceC6737h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.e.b f82613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O0.e.b f82614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82615c;

    public C6734g(O0.e.b r1, O0.e.b r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f82613a = r1
            r0.f82614b = r2
            r0.f82615c = r3
            return
    }

    @Override // p466x0.InterfaceC6737h0
    public final int a(O1.k r2, long r3, int r5) {
            r1 = this;
            int r3 = r2.b()
            O0.e$b r4 = r1.f82614b
            r0 = 0
            int r3 = r4.a(r0, r3)
            O0.e$b r4 = r1.f82613a
            int r4 = r4.a(r0, r5)
            int r4 = -r4
            int r2 = r2.f14403b
            int r2 = r2 + r3
            int r2 = r2 + r4
            int r1 = r1.f82615c
            int r2 = r2 + r1
            return r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L28
        L3:
            boolean r0 = r3 instanceof p466x0.C6734g
            if (r0 != 0) goto L8
            goto L26
        L8:
            x0.g r3 = (p466x0.C6734g) r3
            O0.e$b r0 = r3.f82613a
            O0.e$b r1 = r2.f82613a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L26
        L15:
            O0.e$b r0 = r2.f82614b
            O0.e$b r1 = r3.f82614b
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L26
        L20:
            int r2 = r2.f82615c
            int r3 = r3.f82615c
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
            O0.e$b r0 = r3.f82613a
            float r0 = r0.f14358a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            O0.e$b r2 = r3.f82614b
            float r2 = r2.f14358a
            int r0 = F9.g.b(r2, r0, r1)
            int r3 = r3.f82615c
            int r3 = java.lang.Integer.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Vertical(menuAlignment="
            r0.<init>(r1)
            O0.e$b r1 = r2.f82613a
            r0.append(r1)
            java.lang.String r1 = ", anchorAlignment="
            r0.append(r1)
            O0.e$b r1 = r2.f82614b
            r0.append(r1)
            java.lang.String r1 = ", offset="
            r0.append(r1)
            int r2 = r2.f82615c
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
