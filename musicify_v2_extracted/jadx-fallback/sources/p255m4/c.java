package p255m4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f65093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65095c;

    public c(byte[] r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f65093a = r1
            r0.f65094b = r2
            r0.f65095c = r3
            return
    }

    @Override // z3.z.a
    public final void a(z3.y.a r1) {
            r0 = this;
            java.lang.String r0 = r0.f65094b
            if (r0 == 0) goto L6
            r1.f87203a = r0
        L6:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto L1a
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<m4.c> r1 = p255m4.c.class
            if (r1 == r0) goto Lf
            goto L1a
        Lf:
            m4.c r3 = (p255m4.c) r3
            byte[] r2 = r2.f65093a
            byte[] r3 = r3.f65093a
            boolean r2 = java.util.Arrays.equals(r2, r3)
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            byte[] r0 = r0.f65093a
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            byte[] r0 = r3.f65093a
            int r0 = r0.length
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ICY: title=\""
            r1.<init>(r2)
            java.lang.String r2 = r3.f65094b
            r1.append(r2)
            java.lang.String r2 = "\", url=\""
            r1.append(r2)
            java.lang.String r3 = r3.f65095c
            r1.append(r3)
            java.lang.String r3 = "\", rawMetadata.length=\""
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = "\""
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
