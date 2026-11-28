package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f9074e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String f9075f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f9076g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f9077h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Bundle f9079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J4.t4 f9081d;

    static {
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.v4.f9074e = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.v4.f9075f = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.v4.f9076g = r0
            r0 = 3
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.v4.f9077h = r0
            return
    }

    public v4(int r2) {
            r1 = this;
            android.os.Bundle r0 = android.os.Bundle.EMPTY
            r1.<init>(r2, r0)
            return
    }

    public v4(int r7, android.os.Bundle r8) {
            r6 = this;
            long r3 = android.os.SystemClock.elapsedRealtime()
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r5)
            return
    }

    public v4(int r2, android.os.Bundle r3, long r4, J4.t4 r6) {
            r1 = this;
            r1.<init>()
            if (r6 == 0) goto La
            if (r2 >= 0) goto L8
            goto La
        L8:
            r0 = 0
            goto Lb
        La:
            r0 = 1
        Lb:
            F3.m.n(r0)
            r1.f9078a = r2
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r3)
            r1.f9079b = r0
            r1.f9080c = r4
            if (r6 != 0) goto L22
            if (r2 >= 0) goto L22
            J4.t4 r6 = new J4.t4
            r6.<init>(r2)
        L22:
            r1.f9081d = r6
            return
    }

    public static J4.v4 a(android.os.Bundle r8) {
            java.lang.String r0 = J4.v4.f9074e
            r1 = -1
            int r3 = r8.getInt(r0, r1)
            java.lang.String r0 = J4.v4.f9075f
            android.os.Bundle r0 = r8.getBundle(r0)
            android.os.Bundle r0 = C3.d0.n(r0)
            java.lang.String r1 = J4.v4.f9076g
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r5 = r8.getLong(r1, r4)
            java.lang.String r1 = J4.v4.f9077h
            android.os.Bundle r8 = r8.getBundle(r1)
            if (r8 == 0) goto L29
            J4.t4 r8 = J4.t4.a(r8)
        L27:
            r7 = r8
            goto L33
        L29:
            if (r3 == 0) goto L31
            J4.t4 r8 = new J4.t4
            r8.<init>(r3)
            goto L27
        L31:
            r8 = 0
            goto L27
        L33:
            J4.v4 r2 = new J4.v4
            if (r0 != 0) goto L39
            android.os.Bundle r0 = android.os.Bundle.EMPTY
        L39:
            r4 = r0
            r2.<init>(r3, r4, r5, r7)
            return r2
    }

    public final android.os.Bundle b() {
            r4 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = J4.v4.f9074e
            int r2 = r4.f9078a
            r0.putInt(r1, r2)
            java.lang.String r1 = J4.v4.f9075f
            android.os.Bundle r2 = r4.f9079b
            r0.putBundle(r1, r2)
            java.lang.String r1 = J4.v4.f9076g
            long r2 = r4.f9080c
            r0.putLong(r1, r2)
            J4.t4 r4 = r4.f9081d
            if (r4 == 0) goto L27
            android.os.Bundle r4 = r4.b()
            java.lang.String r1 = J4.v4.f9077h
            r0.putBundle(r1, r4)
        L27:
            return r0
    }
}
