package Of;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Of.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.app.PendingIntent f15052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15053b;

    public c(android.app.PendingIntent r1, boolean r2) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto La
            r0.f15052a = r1
            r0.f15053b = r2
            return
        La:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null pendingIntent"
            r0.<init>(r1)
            throw r0
    }

    @Override // Of.b
    public final android.app.PendingIntent a() {
            r0 = this;
            android.app.PendingIntent r0 = r0.f15052a
            return r0
    }

    @Override // Of.b
    public final boolean b() {
            r0 = this;
            boolean r0 = r0.f15053b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L1d
        L3:
            boolean r0 = r3 instanceof Of.b
            if (r0 == 0) goto L1f
            Of.b r3 = (Of.b) r3
            android.app.PendingIntent r0 = r3.a()
            android.app.PendingIntent r1 = r2.f15052a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1f
            boolean r2 = r2.f15053b
            boolean r3 = r3.b()
            if (r2 != r3) goto L1f
        L1d:
            r2 = 1
            return r2
        L1f:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            android.app.PendingIntent r0 = r2.f15052a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            r1 = 1
            boolean r2 = r2.f15053b
            if (r1 == r2) goto L13
            r2 = 1237(0x4d5, float:1.733E-42)
            goto L15
        L13:
            r2 = 1231(0x4cf, float:1.725E-42)
        L15:
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            android.app.PendingIntent r0 = r3.f15052a
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ReviewInfo{pendingIntent="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", isNoOp="
            r1.append(r0)
            boolean r3 = r3.f15053b
            r1.append(r3)
            java.lang.String r3 = "}"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
