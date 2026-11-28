package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            U3.n$h r7 = (U3.n.h) r7
            U3.n$h r8 = (U3.n.h) r8
            boolean r6 = r7.f22031e
            if (r6 == 0) goto Lf
            boolean r6 = r7.f22034h
            if (r6 == 0) goto Lf
            Uf.j0<java.lang.Integer> r6 = U3.n.f21931k
            goto L15
        Lf:
            Uf.j0<java.lang.Integer> r6 = U3.n.f21931k
            Uf.j0 r6 = r6.a()
        L15:
            z3.r r0 = r7.f22017d
            java.lang.String r0 = r0.f86895Q
            z3.r r1 = r8.f22017d
            java.lang.String r1 = r1.f86895Q
            boolean r2 = java.util.Objects.equals(r0, r1)
            if (r2 == 0) goto L24
            goto L42
        L24:
            java.lang.String r2 = "PQ"
            boolean r3 = r2.equals(r0)
            if (r3 != 0) goto L46
            java.lang.String r3 = "HLG"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L35
            goto L46
        L35:
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L44
            boolean r0 = r3.equals(r1)
            if (r0 == 0) goto L42
            goto L44
        L42:
            r0 = 0
            goto L47
        L44:
            r0 = -1
            goto L47
        L46:
            r0 = 1
        L47:
            Uf.v r0 = Uf.AbstractC2495v.a.f(r0)
            U3.n$d r1 = r7.f22032f
            boolean r1 = r1.f86603F
            int r2 = r7.f22036k
            int r3 = r8.f22036k
            if (r1 == 0) goto L67
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            Uf.j0<java.lang.Integer> r5 = U3.n.f21931k
            Uf.j0 r5 = r5.a()
            Uf.v r0 = r0.b(r1, r4, r5)
        L67:
            boolean r1 = r7.f22029a0
            boolean r4 = r8.f22029a0
            Uf.v r0 = r0.c(r1, r4)
            int r1 = r7.l
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r4 = r8.l
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            Uf.v r0 = r0.b(r1, r4, r6)
            boolean r1 = r7.f22025W
            if (r1 == 0) goto L8f
            boolean r1 = r7.f22027Y
            if (r1 == 0) goto L8f
            int r1 = r7.f22028Z
            int r4 = r8.f22028Z
            Uf.v r0 = r0.a(r1, r4)
        L8f:
            boolean r7 = r7.f22026X
            boolean r8 = r8.f22026X
            Uf.v r7 = r0.c(r7, r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            Uf.v r6 = r7.b(r8, r0, r6)
            int r6 = r6.e()
            return r6
    }
}
