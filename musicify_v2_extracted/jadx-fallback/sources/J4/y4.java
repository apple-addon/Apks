package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y4 implements J4.w4.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String f9135f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f9136g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f9137h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.String f9138i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.String f9139j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.lang.String f9140k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.ComponentName f9143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f9144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.os.Bundle f9145e;

    static {
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.y4.f9135f = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.y4.f9136g = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.y4.f9137h = r0
            r0 = 3
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.y4.f9138i = r0
            r0 = 4
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.y4.f9139j = r0
            r0 = 5
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.y4.f9140k = r0
            return
    }

    public y4(android.content.ComponentName r5, int r6) {
            r4 = this;
            java.lang.String r0 = r5.getPackageName()
            android.os.Bundle r1 = android.os.Bundle.EMPTY
            r4.<init>()
            java.lang.String r2 = android.os.Build.MANUFACTURER
            java.lang.String r3 = "samsung"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L19
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 36
            if (r2 == r3) goto L1f
        L19:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L21
        L1f:
            r2 = 1
            goto L22
        L21:
            r2 = 0
        L22:
            F3.m.n(r2)
            r4.f9141a = r6
            r6 = 101(0x65, float:1.42E-43)
            r4.f9142b = r6
            r4.f9143c = r5
            r4.f9144d = r0
            r4.f9145e = r1
            return
    }

    @Override // J4.w4.a
    public final android.content.ComponentName A() {
            r0 = this;
            android.content.ComponentName r0 = r0.f9143c
            return r0
    }

    @Override // J4.w4.a
    public final boolean B() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // J4.w4.a
    public final android.media.session.MediaSession.Token C() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof J4.y4
            if (r0 != 0) goto L5
            goto L16
        L5:
            J4.y4 r3 = (J4.y4) r3
            int r0 = r3.f9142b
            int r1 = r2.f9142b
            if (r1 == r0) goto Le
            goto L16
        Le:
            r0 = 100
            if (r1 == r0) goto L21
            r0 = 101(0x65, float:1.42E-43)
            if (r1 == r0) goto L18
        L16:
            r2 = 0
            return r2
        L18:
            android.content.ComponentName r2 = r2.f9143c
            android.content.ComponentName r3 = r3.f9143c
            boolean r2 = java.util.Objects.equals(r2, r3)
            return r2
        L21:
            r2 = 1
            return r2
    }

    @Override // J4.w4.a
    public final int getType() {
            r1 = this;
            int r1 = r1.f9142b
            r0 = 101(0x65, float:1.42E-43)
            if (r1 == r0) goto L8
            r1 = 0
            return r1
        L8:
            r1 = 2
            return r1
    }

    @Override // J4.w4.a
    public final int getUid() {
            r0 = this;
            int r0 = r0.f9141a
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f9142b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            android.content.ComponentName r2 = r2.f9143c
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r2, r1}
            int r2 = java.util.Objects.hash(r2)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SessionToken {legacy, uid="
            r0.<init>(r1)
            int r2 = r2.f9141a
            java.lang.String r1 = "}"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }

    @Override // J4.w4.a
    public final android.os.Bundle u() {
            r1 = this;
            android.os.Bundle r0 = new android.os.Bundle
            android.os.Bundle r1 = r1.f9145e
            r0.<init>(r1)
            return r0
    }

    @Override // J4.w4.a
    public final java.lang.String v() {
            r0 = this;
            java.lang.String r0 = r0.f9144d
            return r0
    }

    @Override // J4.w4.a
    public final java.lang.Object w() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // J4.w4.a
    public final java.lang.String x() {
            r0 = this;
            android.content.ComponentName r0 = r0.f9143c
            if (r0 != 0) goto L7
            java.lang.String r0 = ""
            return r0
        L7:
            java.lang.String r0 = r0.getClassName()
            return r0
    }

    @Override // J4.w4.a
    public final int y() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // J4.w4.a
    public final android.os.Bundle z() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = J4.y4.f9135f
            r2 = 0
            r0.putBundle(r1, r2)
            java.lang.String r1 = J4.y4.f9136g
            int r2 = r3.f9141a
            r0.putInt(r1, r2)
            java.lang.String r1 = J4.y4.f9137h
            int r2 = r3.f9142b
            r0.putInt(r1, r2)
            java.lang.String r1 = J4.y4.f9138i
            android.content.ComponentName r2 = r3.f9143c
            r0.putParcelable(r1, r2)
            java.lang.String r1 = J4.y4.f9139j
            java.lang.String r2 = r3.f9144d
            r0.putString(r1, r2)
            java.lang.String r1 = J4.y4.f9140k
            android.os.Bundle r3 = r3.f9145e
            r0.putBundle(r1, r3)
            return r0
    }
}
