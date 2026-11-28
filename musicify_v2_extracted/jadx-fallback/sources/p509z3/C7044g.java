package p509z3;

/* JADX INFO: renamed from: z3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7044g {
    public C7044g() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L17
        L3:
            if (r2 == 0) goto L19
            java.lang.Class r1 = r2.getClass()
            java.lang.Class<z3.g> r0 = p509z3.C7044g.class
            if (r0 == r1) goto Le
            goto L19
        Le:
            z3.g r2 = (p509z3.C7044g) r2
            r1 = 0
            int r1 = java.lang.Float.compare(r1, r1)
            if (r1 != 0) goto L19
        L17:
            r1 = 1
            return r1
        L19:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            r0 = 0
            int r0 = java.lang.Float.floatToIntBits(r0)
            int r0 = r0 + 16337
            return r0
    }
}
