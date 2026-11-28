package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.app.Notification f12270c;

    public k(int r1, int r2, android.app.Notification r3) {
            r0 = this;
            r0.<init>()
            r0.f12268a = r1
            r0.f12270c = r3
            r0.f12269b = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L4
            r3 = 1
            return r3
        L4:
            r0 = 0
            if (r4 == 0) goto L29
            java.lang.Class r1 = r4.getClass()
            java.lang.Class<M5.k> r2 = M5.k.class
            if (r2 == r1) goto L10
            goto L29
        L10:
            M5.k r4 = (M5.k) r4
            int r1 = r3.f12268a
            int r2 = r4.f12268a
            if (r1 == r2) goto L19
            return r0
        L19:
            int r1 = r3.f12269b
            int r2 = r4.f12269b
            if (r1 == r2) goto L20
            return r0
        L20:
            android.app.Notification r3 = r3.f12270c
            android.app.Notification r4 = r4.f12270c
            boolean r3 = r3.equals(r4)
            return r3
        L29:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f12268a
            int r0 = r0 * 31
            int r1 = r2.f12269b
            int r0 = r0 + r1
            int r0 = r0 * 31
            android.app.Notification r2 = r2.f12270c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ForegroundInfo{mNotificationId="
            r0.<init>(r1)
            int r1 = r2.f12268a
            r0.append(r1)
            java.lang.String r1 = ", mForegroundServiceType="
            r0.append(r1)
            int r1 = r2.f12269b
            r0.append(r1)
            java.lang.String r1 = ", mNotification="
            r0.append(r1)
            android.app.Notification r2 = r2.f12270c
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
