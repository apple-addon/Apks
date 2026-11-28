package p509z3;

/* JADX INFO: renamed from: z3.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7058v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f86979c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f86980d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f86981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f86982b;

    static {
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7058v.f86979c = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7058v.f86980d = r0
            return
    }

    public C7058v(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            java.lang.String r1 = C3.d0.O(r1)
            r0.f86981a = r1
            r0.f86982b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L27
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<z3.v> r3 = p509z3.C7058v.class
            if (r3 == r2) goto L10
            goto L27
        L10:
            z3.v r5 = (p509z3.C7058v) r5
            java.lang.String r2 = r4.f86981a
            java.lang.String r3 = r5.f86981a
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L27
            java.lang.String r4 = r4.f86982b
            java.lang.String r5 = r5.f86982b
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L27
            return r0
        L27:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f86982b
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r1.f86981a
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = 0
        L12:
            int r0 = r0 + r1
            return r0
    }
}
