package p501yg;

/* JADX INFO: renamed from: yg.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6927g extends yg.F.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f85482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f85483b;

    public C6927g(java.lang.String r1, byte[] r2) {
            r0 = this;
            r0.<init>()
            r0.f85482a = r1
            r0.f85483b = r2
            return
    }

    @Override // yg.F.d.a
    public final byte[] a() {
            r0 = this;
            byte[] r0 = r0.f85483b
            return r0
    }

    @Override // yg.F.d.a
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f85482a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L2a
        L3:
            boolean r0 = r3 instanceof yg.F.d.a
            if (r0 == 0) goto L2c
            yg.F$d$a r3 = (yg.F.d.a) r3
            java.lang.String r0 = r3.b()
            java.lang.String r1 = r2.f85482a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
            boolean r0 = r3 instanceof p501yg.C6927g
            if (r0 == 0) goto L1e
            yg.g r3 = (p501yg.C6927g) r3
            byte[] r3 = r3.f85483b
            goto L22
        L1e:
            byte[] r3 = r3.a()
        L22:
            byte[] r2 = r2.f85483b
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
            java.lang.String r0 = r2.f85482a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            byte[] r2 = r2.f85483b
            int r2 = java.util.Arrays.hashCode(r2)
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "File{filename="
            r0.<init>(r1)
            java.lang.String r1 = r2.f85482a
            r0.append(r1)
            java.lang.String r1 = ", contents="
            r0.append(r1)
            byte[] r2 = r2.f85483b
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
