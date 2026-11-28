package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final R3.T f16694d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f16695e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uf.l0 f16697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16698c;

    static {
            R3.T r0 = new R3.T
            r1 = 0
            z3.N[] r2 = new p509z3.N[r1]
            r0.<init>(r2)
            R3.T.f16694d = r0
            int r0 = C3.d0.f1720a
            r0 = 36
            java.lang.String r0 = java.lang.Integer.toString(r1, r0)
            R3.T.f16695e = r0
            return
    }

    public T(p509z3.N... r6) {
            r5 = this;
            r5.<init>()
            Uf.l0 r0 = Uf.E.A(r6)
            r5.f16697b = r0
            int r6 = r6.length
            r5.f16696a = r6
            r6 = 0
        Ld:
            Uf.l0 r0 = r5.f16697b
            int r1 = r0.f22822d
            if (r6 >= r1) goto L3b
            int r1 = r6 + 1
            r2 = r1
        L16:
            int r3 = r0.f22822d
            if (r2 >= r3) goto L39
            java.lang.Object r3 = r0.get(r6)
            z3.N r3 = (p509z3.N) r3
            java.lang.Object r4 = r0.get(r2)
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L36
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Multiple identical TrackGroups added to one TrackGroupArray."
            r3.<init>(r4)
            java.lang.String r4 = ""
            C3.C1005x.e(r4, r3)
        L36:
            int r2 = r2 + 1
            goto L16
        L39:
            r6 = r1
            goto Ld
        L3b:
            return
    }

    public final p509z3.N a(int r1) {
            r0 = this;
            Uf.l0 r0 = r0.f16697b
            java.lang.Object r0 = r0.get(r1)
            z3.N r0 = (p509z3.N) r0
            return r0
    }

    public final int b(p509z3.N r1) {
            r0 = this;
            Uf.l0 r0 = r0.f16697b
            int r0 = r0.indexOf(r1)
            if (r0 < 0) goto L9
            return r0
        L9:
            r0 = -1
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L20
        L3:
            if (r3 == 0) goto L22
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<R3.T> r1 = R3.T.class
            if (r1 == r0) goto Le
            goto L22
        Le:
            R3.T r3 = (R3.T) r3
            int r0 = r2.f16696a
            int r1 = r3.f16696a
            if (r0 != r1) goto L22
            Uf.l0 r2 = r2.f16697b
            Uf.l0 r3 = r3.f16697b
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L22
        L20:
            r2 = 1
            return r2
        L22:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f16698c
            if (r0 != 0) goto Lc
            Uf.l0 r0 = r1.f16697b
            int r0 = r0.hashCode()
            r1.f16698c = r0
        Lc:
            int r1 = r1.f16698c
            return r1
    }

    public final java.lang.String toString() {
            r0 = this;
            Uf.l0 r0 = r0.f16697b
            java.lang.String r0 = r0.toString()
            return r0
    }
}
