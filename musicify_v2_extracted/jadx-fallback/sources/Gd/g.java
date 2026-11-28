package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends Gd.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f5365b;

    public g(byte[] r1, byte[] r2) {
            r0 = this;
            r0.<init>()
            r0.f5364a = r1
            r0.f5365b = r2
            return
    }

    @Override // Gd.q
    public final byte[] a() {
            r0 = this;
            byte[] r0 = r0.f5364a
            return r0
    }

    @Override // Gd.q
    public final byte[] b() {
            r0 = this;
            byte[] r0 = r0.f5365b
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r4 != r3) goto L3
            goto L32
        L3:
            boolean r0 = r4 instanceof Gd.q
            if (r0 == 0) goto L34
            Gd.q r4 = (Gd.q) r4
            boolean r0 = r4 instanceof Gd.g
            if (r0 == 0) goto L13
            r1 = r4
            Gd.g r1 = (Gd.g) r1
            byte[] r1 = r1.f5364a
            goto L17
        L13:
            byte[] r1 = r4.a()
        L17:
            byte[] r2 = r3.f5364a
            boolean r1 = java.util.Arrays.equals(r2, r1)
            if (r1 == 0) goto L34
            if (r0 == 0) goto L26
            Gd.g r4 = (Gd.g) r4
            byte[] r4 = r4.f5365b
            goto L2a
        L26:
            byte[] r4 = r4.b()
        L2a:
            byte[] r3 = r3.f5365b
            boolean r3 = java.util.Arrays.equals(r3, r4)
            if (r3 == 0) goto L34
        L32:
            r3 = 1
            return r3
        L34:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r2 = this;
            byte[] r0 = r2.f5364a
            int r0 = java.util.Arrays.hashCode(r0)
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            byte[] r2 = r2.f5365b
            int r2 = java.util.Arrays.hashCode(r2)
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ExperimentIds{clearBlob="
            r0.<init>(r1)
            byte[] r1 = r2.f5364a
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ", encryptedBlob="
            r0.append(r1)
            byte[] r2 = r2.f5365b
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
