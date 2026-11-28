package p274n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p274n4.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f65684b;

    public b(java.lang.String r1, byte[] r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f65684b = r2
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
            java.lang.Class<n4.b> r3 = p274n4.b.class
            if (r3 == r2) goto L10
            goto L27
        L10:
            n4.b r5 = (p274n4.b) r5
            java.lang.String r2 = r4.f65708a
            java.lang.String r3 = r5.f65708a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L27
            byte[] r4 = r4.f65684b
            byte[] r5 = r5.f65684b
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L27
            return r0
        L27:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f65708a
            r1 = 527(0x20f, float:7.38E-43)
            r2 = 31
            int r0 = J3.C.a(r1, r2, r0)
            byte[] r3 = r3.f65684b
            int r3 = java.util.Arrays.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }
}
