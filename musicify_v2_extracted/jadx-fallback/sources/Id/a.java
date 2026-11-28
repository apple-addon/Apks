package Id;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Id.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f7595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f7596b;

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public a(java.util.ArrayList r1, byte[] r2) {
            r0 = this;
            r0.<init>()
            r0.f7595a = r1
            r0.f7596b = r2
            return
    }

    @Override // Id.f
    public final java.lang.Iterable<Hd.p> a() {
            r0 = this;
            java.util.ArrayList r0 = r0.f7595a
            return r0
    }

    @Override // Id.f
    public final byte[] b() {
            r0 = this;
            byte[] r0 = r0.f7596b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L2a
        L3:
            boolean r0 = r3 instanceof Id.f
            if (r0 == 0) goto L2c
            Id.f r3 = (Id.f) r3
            java.lang.Iterable r0 = r3.a()
            java.util.ArrayList r1 = r2.f7595a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
            boolean r0 = r3 instanceof Id.a
            if (r0 == 0) goto L1e
            Id.a r3 = (Id.a) r3
            byte[] r3 = r3.f7596b
            goto L22
        L1e:
            byte[] r3 = r3.b()
        L22:
            byte[] r2 = r2.f7596b
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L2c
        L2a:
            r2 = 1
            return r2
        L2c:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.util.ArrayList r0 = r2.f7595a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            byte[] r2 = r2.f7596b
            int r2 = java.util.Arrays.hashCode(r2)
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BackendRequest{events="
            r0.<init>(r1)
            java.util.ArrayList r1 = r2.f7595a
            r0.append(r1)
            java.lang.String r1 = ", extras="
            r0.append(r1)
            byte[] r2 = r2.f7596b
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
