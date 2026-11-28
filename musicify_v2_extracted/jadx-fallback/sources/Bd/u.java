package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Class<?> f1285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p303od.g f1286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1287d;

    public u() {
            r0 = this;
            r0.<init>()
            return
    }

    public u(java.lang.Class<?> r2, boolean r3) {
            r1 = this;
            r1.<init>()
            r1.f1285b = r2
            r0 = 0
            r1.f1286c = r0
            r1.f1287d = r3
            if (r3 == 0) goto L17
            java.lang.String r2 = r2.getName()
            int r2 = r2.hashCode()
            int r2 = r2 + 1
            goto L1f
        L17:
            java.lang.String r2 = r2.getName()
            int r2 = r2.hashCode()
        L1f:
            r1.f1284a = r2
            return
    }

    public u(p303od.g r2) {
            r1 = this;
            r1.<init>()
            r1.f1286c = r2
            r0 = 0
            r1.f1285b = r0
            r0 = 0
            r1.f1287d = r0
            int r2 = r2.f67371c
            int r2 = r2 + (-1)
            r1.f1284a = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L2a
        L3:
            if (r3 != r2) goto L6
            goto L1f
        L6:
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<Bd.u> r1 = Bd.u.class
            if (r0 == r1) goto Lf
            goto L2a
        Lf:
            Bd.u r3 = (Bd.u) r3
            boolean r0 = r3.f1287d
            boolean r1 = r2.f1287d
            if (r0 != r1) goto L2a
            java.lang.Class<?> r0 = r2.f1285b
            if (r0 == 0) goto L21
            java.lang.Class<?> r2 = r3.f1285b
            if (r2 != r0) goto L2a
        L1f:
            r2 = 1
            return r2
        L21:
            od.g r2 = r2.f1286c
            od.g r3 = r3.f1286c
            boolean r2 = r2.equals(r3)
            return r2
        L2a:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f1284a
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            boolean r0 = r5.f1287d
            java.lang.Class<?> r1 = r5.f1285b
            java.lang.String r2 = "}"
            java.lang.String r3 = ", typed? "
            if (r1 == 0) goto L26
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r4 = "{class: "
            r5.<init>(r4)
            java.lang.String r1 = r1.getName()
            r5.append(r1)
            r5.append(r3)
            r5.append(r0)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            return r5
        L26:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "{type: "
            r1.<init>(r4)
            od.g r5 = r5.f1286c
            r1.append(r5)
            r1.append(r3)
            r1.append(r0)
            r1.append(r2)
            java.lang.String r5 = r1.toString()
            return r5
    }
}
