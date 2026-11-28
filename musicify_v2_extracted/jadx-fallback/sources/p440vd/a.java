package p440vd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements java.io.Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<?> f77660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f77661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f77662c;

    public a(java.lang.Class<?> r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f77660a = r1
            java.lang.String r1 = r1.getName()
            int r1 = r1.hashCode()
            r0.f77661b = r1
            if (r2 == 0) goto L17
            int r1 = r2.length()
            if (r1 != 0) goto L18
        L17:
            r2 = 0
        L18:
            r0.f77662c = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<vd.a> r3 = p440vd.a.class
            if (r2 == r3) goto L11
            return r1
        L11:
            vd.a r5 = (p440vd.a) r5
            java.lang.Class<?> r5 = r5.f77660a
            java.lang.Class<?> r4 = r4.f77660a
            if (r4 != r5) goto L1a
            return r0
        L1a:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f77661b
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[NamedType, class "
            r0.<init>(r1)
            java.lang.Class<?> r1 = r3.f77660a
            java.lang.String r2 = ", name: "
            J3.I.b(r1, r0, r2)
            java.lang.String r1 = r3.f77662c
            if (r1 != 0) goto L15
            java.lang.String r3 = "null"
            goto L22
        L15:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "'"
            r1.<init>(r2)
            java.lang.String r3 = r3.f77662c
            java.lang.String r3 = J3.B.a(r1, r3, r2)
        L22:
            java.lang.String r1 = "]"
            java.lang.String r3 = J3.B.a(r0, r3, r1)
            return r3
    }
}
