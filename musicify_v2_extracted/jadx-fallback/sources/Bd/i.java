package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements java.io.Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<java.lang.Enum<?>> f1254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p205jd.e[] f1255b;

    public i(java.lang.Class<java.lang.Enum<?>> r1, p205jd.e[] r2) {
            r0 = this;
            r0.<init>()
            r0.f1254a = r1
            java.lang.Object[] r1 = r1.getEnumConstants()
            java.lang.Enum[] r1 = (java.lang.Enum[]) r1
            r0.f1255b = r2
            return
    }

    public static Bd.i a(p342qd.f<?> r7, java.lang.Class<java.lang.Enum<?>> r8) {
            java.lang.annotation.Annotation[] r0 = Bd.g.f1245a
            java.lang.Class r0 = r8.getSuperclass()
            java.lang.Class<java.lang.Enum> r1 = java.lang.Enum.class
            if (r0 == r1) goto Lf
            java.lang.Class r0 = r8.getSuperclass()
            goto L10
        Lf:
            r0 = r8
        L10:
            java.lang.Object[] r1 = r0.getEnumConstants()
            java.lang.Enum[] r1 = (java.lang.Enum[]) r1
            if (r1 == 0) goto L48
            od.a r7 = r7.c()
            int r2 = r1.length
            java.lang.String[] r2 = new java.lang.String[r2]
            java.lang.String[] r7 = r7.f(r0, r1, r2)
            int r0 = r1.length
            jd.e[] r0 = new p205jd.e[r0]
            int r2 = r1.length
            r3 = 0
        L28:
            if (r3 >= r2) goto L42
            r4 = r1[r3]
            r5 = r7[r3]
            if (r5 != 0) goto L34
            java.lang.String r5 = r4.name()
        L34:
            int r4 = r4.ordinal()
            jd.e r6 = new jd.e
            r6.<init>(r5)
            r0[r4] = r6
            int r3 = r3 + 1
            goto L28
        L42:
            Bd.i r7 = new Bd.i
            r7.<init>(r8, r0)
            return r7
        L48:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.getName()
            java.lang.String r0 = "Cannot determine enum constants for Class "
            java.lang.String r8 = r0.concat(r8)
            r7.<init>(r8)
            throw r7
    }
}
