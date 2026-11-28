package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I3.z0 f7190b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.L<java.lang.Integer> f7191a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Uf.L<java.lang.Integer> f7192a;
    }

    static {
            I3.z0$a r0 = new I3.z0$a
            r0.<init>()
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 2
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            Uf.L r1 = Uf.L.u(r3, r1)
            r0.f7192a = r1
            I3.z0 r1 = new I3.z0
            r1.<init>(r0)
            I3.z0.f7190b = r1
            return
    }

    public z0(I3.z0.a r1) {
            r0 = this;
            r0.<init>()
            Uf.L<java.lang.Integer> r1 = r1.f7192a
            r0.f7191a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof I3.z0
            if (r0 != 0) goto L5
            goto L13
        L5:
            I3.z0 r2 = (I3.z0) r2
            Uf.L<java.lang.Integer> r2 = r2.f7191a
            Uf.L<java.lang.Integer> r1 = r1.f7191a
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L13
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r8 = this;
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r1 = 0
            r2 = 0
            Uf.L<java.lang.Integer> r0 = r8.f7191a
            r4 = r3
            r5 = r3
            r6 = r3
            r7 = r3
            java.lang.Object[] r8 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7}
            int r8 = java.util.Objects.hash(r8)
            return r8
    }
}
