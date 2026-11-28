package p272n2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p272n2.b f65669e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65673d;

    static {
            n2.b r0 = new n2.b
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            p272n2.b.f65669e = r0
            return
    }

    public b(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f65670a = r1
            r0.f65671b = r2
            r0.f65672c = r3
            r0.f65673d = r4
            return
    }

    public static p272n2.b a(int r1, int r2, int r3, int r4) {
            if (r1 != 0) goto Lb
            if (r2 != 0) goto Lb
            if (r3 != 0) goto Lb
            if (r4 != 0) goto Lb
            n2.b r1 = p272n2.b.f65669e
            return r1
        Lb:
            n2.b r0 = new n2.b
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static p272n2.b b(android.graphics.Insets r3) {
            int r0 = r3.left
            int r1 = r3.top
            int r2 = r3.right
            int r3 = r3.bottom
            n2.b r3 = a(r0, r1, r2, r3)
            return r3
    }

    public final android.graphics.Insets c() {
            r3 = this;
            int r0 = r3.f65670a
            int r1 = r3.f65671b
            int r2 = r3.f65672c
            int r3 = r3.f65673d
            android.graphics.Insets r3 = android.graphics.Insets.of(r0, r1, r2, r3)
            return r3
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L2f
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<n2.b> r3 = p272n2.b.class
            if (r3 == r2) goto L10
            goto L2f
        L10:
            n2.b r5 = (p272n2.b) r5
            int r2 = r4.f65673d
            int r3 = r5.f65673d
            if (r2 == r3) goto L19
            return r1
        L19:
            int r2 = r4.f65670a
            int r3 = r5.f65670a
            if (r2 == r3) goto L20
            return r1
        L20:
            int r2 = r4.f65672c
            int r3 = r5.f65672c
            if (r2 == r3) goto L27
            return r1
        L27:
            int r4 = r4.f65671b
            int r5 = r5.f65671b
            if (r4 == r5) goto L2e
            return r1
        L2e:
            return r0
        L2f:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f65670a
            int r0 = r0 * 31
            int r1 = r2.f65671b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f65672c
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r2 = r2.f65673d
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Insets{left="
            r0.<init>(r1)
            int r1 = r2.f65670a
            r0.append(r1)
            java.lang.String r1 = ", top="
            r0.append(r1)
            int r1 = r2.f65671b
            r0.append(r1)
            java.lang.String r1 = ", right="
            r0.append(r1)
            int r1 = r2.f65672c
            r0.append(r1)
            java.lang.String r1 = ", bottom="
            r0.append(r1)
            int r2 = r2.f65673d
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
