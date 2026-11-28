package O4;

/* JADX INFO: renamed from: O4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1795e extends O4.N<java.lang.Boolean> {
    @Override // O4.N
    public final java.lang.Object a(java.lang.String r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r2 = "bundle"
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = "key"
            kotlin.jvm.internal.l.g(r3, r2)
            boolean r2 = r4.containsKey(r3)
            r0 = 0
            if (r2 == 0) goto L30
            boolean r2 = p218k5.b.d(r3, r4)
            if (r2 == 0) goto L18
            goto L30
        L18:
            r2 = 0
            boolean r2 = r4.getBoolean(r3, r2)
            if (r2 != 0) goto L2b
            r1 = 1
            boolean r4 = r4.getBoolean(r3, r1)
            if (r4 == r1) goto L27
            goto L2b
        L27:
            B3.h.n(r3)
            throw r0
        L2b:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L30:
            return r0
    }

    @Override // O4.N
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = "boolean"
            return r0
    }

    @Override // O4.N
    public final java.lang.Boolean d(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "true"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lf
            r0 = 1
            goto L18
        Lf:
            java.lang.String r0 = "false"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1d
            r0 = 0
        L18:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "A boolean NavType only accepts \"true\" or \"false\" values."
            r0.<init>(r1)
            throw r0
    }

    @Override // O4.N
    public final void e(android.os.Bundle r1, java.lang.String r2, java.lang.Boolean r3) {
            r0 = this;
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            java.lang.String r3 = "key"
            kotlin.jvm.internal.l.g(r2, r3)
            r1.putBoolean(r2, r0)
            return
    }
}
