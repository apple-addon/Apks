package O4;

/* JADX INFO: renamed from: O4.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1807q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public O4.L f14714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.os.Bundle f14715c;

    public C1807q(int r1) {
            r0 = this;
            r0.<init>()
            r0.f14713a = r1
            r1 = 0
            r0.f14714b = r1
            r0.f14715c = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof O4.C1807q
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            O4.q r5 = (O4.C1807q) r5
            int r1 = r5.f14713a
            int r3 = r4.f14713a
            if (r3 == r1) goto L13
            return r2
        L13:
            O4.L r1 = r4.f14714b
            O4.L r3 = r5.f14714b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            android.os.Bundle r4 = r4.f14715c
            android.os.Bundle r5 = r5.f14715c
            boolean r1 = kotlin.jvm.internal.l.c(r4, r5)
            if (r1 == 0) goto L29
            return r0
        L29:
            if (r4 == 0) goto L34
            if (r5 == 0) goto L34
            boolean r4 = Bf.d.a(r4, r5)
            if (r4 == 0) goto L34
            return r0
        L34:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f14713a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            O4.L r1 = r2.f14714b
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = 0
        L12:
            int r0 = r0 + r1
            android.os.Bundle r2 = r2.f14715c
            if (r2 == 0) goto L1f
            int r0 = r0 * 31
            int r2 = Bf.d.b(r2)
            int r2 = r2 + r0
            return r2
        L1f:
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<O4.q> r1 = O4.C1807q.class
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = "(0x"
            r0.append(r1)
            int r1 = r2.f14713a
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            O4.L r1 = r2.f14714b
            if (r1 == 0) goto L2f
            java.lang.String r1 = " navOptions="
            r0.append(r1)
            O4.L r2 = r2.f14714b
            r0.append(r2)
        L2f:
            java.lang.String r2 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }
}
