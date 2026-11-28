package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements java.io.Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p303od.r f67398d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p303od.r f67399e = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f67400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f67401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p205jd.e f67402c;

    static {
            od.r r0 = new od.r
            java.lang.String r1 = ""
            r2 = 0
            r0.<init>(r1, r2)
            p303od.r.f67398d = r0
            od.r r0 = new od.r
            java.lang.String r3 = new java.lang.String
            r3.<init>(r1)
            r0.<init>(r3, r2)
            p303od.r.f67399e = r0
            return
    }

    public r(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            java.lang.annotation.Annotation[] r0 = Bd.g.f1245a
            if (r2 != 0) goto L9
            java.lang.String r2 = ""
        L9:
            r1.f67400a = r2
            r1.f67401b = r3
            return
    }

    public static p303od.r a(java.lang.String r2) {
            if (r2 == 0) goto L16
            int r0 = r2.length()
            if (r0 != 0) goto L9
            goto L16
        L9:
            od.r r0 = new od.r
            nd.f r1 = p282nd.f.f65882b
            java.lang.String r2 = r1.a(r2)
            r1 = 0
            r0.<init>(r2, r1)
            return r0
        L16:
            od.r r2 = p303od.r.f67398d
            return r2
    }

    public static p303od.r b(java.lang.String r2, java.lang.String r3) {
            if (r2 != 0) goto L4
            java.lang.String r2 = ""
        L4:
            if (r3 != 0) goto Lf
            int r0 = r2.length()
            if (r0 != 0) goto Lf
            od.r r2 = p303od.r.f67398d
            return r2
        Lf:
            od.r r0 = new od.r
            nd.f r1 = p282nd.f.f65882b
            java.lang.String r2 = r1.a(r2)
            r0.<init>(r2, r3)
            return r0
    }

    public final boolean c() {
            r1 = this;
            java.lang.String r0 = r1.f67401b
            if (r0 != 0) goto Le
            java.lang.String r1 = r1.f67400a
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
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
            java.lang.Class<od.r> r3 = p303od.r.class
            if (r2 == r3) goto L11
            return r1
        L11:
            od.r r5 = (p303od.r) r5
            java.lang.String r2 = r5.f67400a
            java.lang.String r3 = r4.f67400a
            if (r3 != 0) goto L1c
            if (r2 == 0) goto L23
            return r1
        L1c:
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L23
            return r1
        L23:
            java.lang.String r5 = r5.f67401b
            java.lang.String r4 = r4.f67401b
            if (r4 != 0) goto L2d
            if (r5 != 0) goto L2c
            return r0
        L2c:
            return r1
        L2d:
            boolean r4 = r4.equals(r5)
            return r4
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f67400a
            java.lang.String r1 = r1.f67401b
            if (r1 != 0) goto Lb
            int r1 = r0.hashCode()
            return r1
        Lb:
            int r1 = r1.hashCode()
            int r0 = r0.hashCode()
            r1 = r1 ^ r0
            return r1
    }

    public java.lang.Object readResolve() {
            r2 = this;
            java.lang.String r0 = r2.f67401b
            if (r0 != 0) goto L12
            java.lang.String r0 = r2.f67400a
            if (r0 == 0) goto L10
            java.lang.String r1 = ""
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L12
        L10:
            od.r r2 = p303od.r.f67398d
        L12:
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = r3.f67400a
            java.lang.String r3 = r3.f67401b
            if (r3 != 0) goto L7
            return r0
        L7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "{"
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = "}"
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
