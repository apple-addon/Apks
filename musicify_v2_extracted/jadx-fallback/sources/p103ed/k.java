package p103ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Class<?> f57239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Class<?> f57240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Class<?> f57241c;

    public k() {
            r0 = this;
            r0.<init>()
            return
    }

    public k(java.lang.Class<?> r1, java.lang.Class<?> r2, java.lang.Class<?> r3) {
            r0 = this;
            r0.<init>()
            r0.f57239a = r1
            r0.f57240b = r2
            r0.f57241c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L34
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<ed.k> r3 = p103ed.k.class
            if (r3 == r2) goto L10
            goto L34
        L10:
            ed.k r5 = (p103ed.k) r5
            java.lang.Class<?> r2 = r4.f57239a
            java.lang.Class<?> r3 = r5.f57239a
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1d
            return r1
        L1d:
            java.lang.Class<?> r2 = r4.f57240b
            java.lang.Class<?> r3 = r5.f57240b
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L28
            return r1
        L28:
            java.lang.Class<?> r4 = r4.f57241c
            java.lang.Class<?> r5 = r5.f57241c
            boolean r4 = p103ed.l.b(r4, r5)
            if (r4 != 0) goto L33
            return r1
        L33:
            return r0
        L34:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            java.lang.Class<?> r0 = r2.f57239a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Class<?> r1 = r2.f57240b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.Class<?> r2 = r2.f57241c
            if (r2 == 0) goto L1a
            int r2 = r2.hashCode()
            goto L1b
        L1a:
            r2 = 0
        L1b:
            int r1 = r1 + r2
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MultiClassKey{first="
            r0.<init>(r1)
            java.lang.Class<?> r1 = r2.f57239a
            r0.append(r1)
            java.lang.String r1 = ", second="
            r0.append(r1)
            java.lang.Class<?> r2 = r2.f57240b
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
