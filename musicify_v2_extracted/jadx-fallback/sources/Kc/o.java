package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Ic.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f10904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Class<?> f10907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Class<?> f10908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ic.f f10909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p103ed.b f10910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Ic.i f10911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10912j;

    public o(java.lang.Object r2, Ic.f r3, int r4, int r5, p103ed.b r6, java.lang.Class r7, java.lang.Class r8, Ic.i r9) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.f10904b = r2
            java.lang.String r2 = "Signature must not be null"
            P0.o.h(r3, r2)
            r1.f10909g = r3
            r1.f10905c = r4
            r1.f10906d = r5
            P0.o.h(r6, r0)
            r1.f10910h = r6
            java.lang.String r2 = "Resource class must not be null"
            P0.o.h(r7, r2)
            r1.f10907e = r7
            java.lang.String r2 = "Transcode class must not be null"
            P0.o.h(r8, r2)
            r1.f10908f = r8
            P0.o.h(r9, r0)
            r1.f10911i = r9
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof Kc.o
            if (r0 == 0) goto L50
            Kc.o r3 = (Kc.o) r3
            java.lang.Object r0 = r3.f10904b
            java.lang.Object r1 = r2.f10904b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L50
            Ic.f r0 = r2.f10909g
            Ic.f r1 = r3.f10909g
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L50
            int r0 = r2.f10906d
            int r1 = r3.f10906d
            if (r0 != r1) goto L50
            int r0 = r2.f10905c
            int r1 = r3.f10905c
            if (r0 != r1) goto L50
            ed.b r0 = r2.f10910h
            ed.b r1 = r3.f10910h
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L50
            java.lang.Class<?> r0 = r2.f10907e
            java.lang.Class<?> r1 = r3.f10907e
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L50
            java.lang.Class<?> r0 = r2.f10908f
            java.lang.Class<?> r1 = r3.f10908f
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L50
            Ic.i r2 = r2.f10911i
            Ic.i r3 = r3.f10911i
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L50
            r2 = 1
            return r2
        L50:
            r2 = 0
            return r2
    }

    @Override // Ic.f
    public final int hashCode() {
            r2 = this;
            int r0 = r2.f10912j
            if (r0 != 0) goto L4f
            java.lang.Object r0 = r2.f10904b
            int r0 = r0.hashCode()
            r2.f10912j = r0
            int r0 = r0 * 31
            Ic.f r1 = r2.f10909g
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r2.f10905c
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r2.f10906d
            int r1 = r1 + r0
            r2.f10912j = r1
            int r1 = r1 * 31
            ed.b r0 = r2.f10910h
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            r2.f10912j = r0
            int r0 = r0 * 31
            java.lang.Class<?> r1 = r2.f10907e
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r2.f10912j = r1
            int r1 = r1 * 31
            java.lang.Class<?> r0 = r2.f10908f
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            r2.f10912j = r0
            int r0 = r0 * 31
            Ic.i r1 = r2.f10911i
            ed.b r1 = r1.f7594b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r2.f10912j = r1
        L4f:
            int r2 = r2.f10912j
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EngineKey{model="
            r0.<init>(r1)
            java.lang.Object r1 = r2.f10904b
            r0.append(r1)
            java.lang.String r1 = ", width="
            r0.append(r1)
            int r1 = r2.f10905c
            r0.append(r1)
            java.lang.String r1 = ", height="
            r0.append(r1)
            int r1 = r2.f10906d
            r0.append(r1)
            java.lang.String r1 = ", resourceClass="
            r0.append(r1)
            java.lang.Class<?> r1 = r2.f10907e
            r0.append(r1)
            java.lang.String r1 = ", transcodeClass="
            r0.append(r1)
            java.lang.Class<?> r1 = r2.f10908f
            r0.append(r1)
            java.lang.String r1 = ", signature="
            r0.append(r1)
            Ic.f r1 = r2.f10909g
            r0.append(r1)
            java.lang.String r1 = ", hashCode="
            r0.append(r1)
            int r1 = r2.f10912j
            r0.append(r1)
            java.lang.String r1 = ", transformations="
            r0.append(r1)
            ed.b r1 = r2.f10910h
            r0.append(r1)
            java.lang.String r1 = ", options="
            r0.append(r1)
            Ic.i r2 = r2.f10911i
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
