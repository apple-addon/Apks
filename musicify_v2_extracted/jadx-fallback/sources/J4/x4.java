package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x4 implements J4.w4.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.lang.String f9106k = null;
    public static final java.lang.String l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.lang.String f9107m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final java.lang.String f9108n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final java.lang.String f9109o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final java.lang.String f9110p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final java.lang.String f9111q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final java.lang.String f9112r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final java.lang.String f9113s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final java.lang.String f9114t = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f9119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f9120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.content.ComponentName f9121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.os.IBinder f9122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final android.os.Bundle f9123i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.media.session.MediaSession.Token f9124j;

    static {
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.x4.f9106k = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.x4.l = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.x4.f9107m = r0
            r0 = 3
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.x4.f9108n = r0
            r0 = 4
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.x4.f9109o = r0
            r0 = 5
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.x4.f9110p = r0
            r0 = 6
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.x4.f9111q = r0
            r0 = 7
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.x4.f9112r = r0
            r0 = 8
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.x4.f9113s = r0
            r0 = 9
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.x4.f9114t = r0
            return
    }

    public x4(int r1, int r2, int r3, int r4, java.lang.String r5, java.lang.String r6, android.content.ComponentName r7, android.os.IBinder r8, android.os.Bundle r9, android.media.session.MediaSession.Token r10) {
            r0 = this;
            r0.<init>()
            r0.f9115a = r1
            r0.f9116b = r2
            r0.f9117c = r3
            r0.f9118d = r4
            r0.f9119e = r5
            r0.f9120f = r6
            r0.f9121g = r7
            r0.f9122h = r8
            r0.f9123i = r9
            r0.f9124j = r10
            return
    }

    @Override // J4.w4.a
    public final android.content.ComponentName A() {
            r0 = this;
            android.content.ComponentName r0 = r0.f9121g
            return r0
    }

    @Override // J4.w4.a
    public final boolean B() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // J4.w4.a
    public final android.media.session.MediaSession.Token C() {
            r0 = this;
            android.media.session.MediaSession$Token r0 = r0.f9124j
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof J4.x4
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            J4.x4 r4 = (J4.x4) r4
            int r0 = r4.f9115a
            int r2 = r3.f9115a
            if (r2 != r0) goto L54
            int r0 = r3.f9116b
            int r2 = r4.f9116b
            if (r0 != r2) goto L54
            int r0 = r3.f9117c
            int r2 = r4.f9117c
            if (r0 != r2) goto L54
            int r0 = r3.f9118d
            int r2 = r4.f9118d
            if (r0 != r2) goto L54
            java.lang.String r0 = r3.f9119e
            java.lang.String r2 = r4.f9119e
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 == 0) goto L54
            java.lang.String r0 = r3.f9120f
            java.lang.String r2 = r4.f9120f
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 == 0) goto L54
            android.content.ComponentName r0 = r3.f9121g
            android.content.ComponentName r2 = r4.f9121g
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 == 0) goto L54
            android.os.IBinder r0 = r3.f9122h
            android.os.IBinder r2 = r4.f9122h
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 == 0) goto L54
            android.media.session.MediaSession$Token r3 = r3.f9124j
            android.media.session.MediaSession$Token r4 = r4.f9124j
            boolean r3 = java.util.Objects.equals(r3, r4)
            if (r3 == 0) goto L54
            r3 = 1
            return r3
        L54:
            return r1
    }

    @Override // J4.w4.a
    public final int getType() {
            r0 = this;
            int r0 = r0.f9116b
            return r0
    }

    @Override // J4.w4.a
    public final int getUid() {
            r0 = this;
            int r0 = r0.f9115a
            return r0
    }

    public final int hashCode() {
            r10 = this;
            int r0 = r10.f9115a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r10.f9116b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            int r0 = r10.f9117c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            int r0 = r10.f9118d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            android.os.IBinder r8 = r10.f9122h
            android.media.session.MediaSession$Token r9 = r10.f9124j
            java.lang.String r5 = r10.f9119e
            java.lang.String r6 = r10.f9120f
            android.content.ComponentName r7 = r10.f9121g
            java.lang.Object[] r10 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9}
            int r10 = java.util.Objects.hash(r10)
            return r10
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SessionToken {pkg="
            r0.<init>(r1)
            java.lang.String r1 = r2.f9119e
            r0.append(r1)
            java.lang.String r1 = " type="
            r0.append(r1)
            int r1 = r2.f9116b
            r0.append(r1)
            java.lang.String r1 = " libraryVersion="
            r0.append(r1)
            int r1 = r2.f9117c
            r0.append(r1)
            java.lang.String r1 = " interfaceVersion="
            r0.append(r1)
            int r1 = r2.f9118d
            r0.append(r1)
            java.lang.String r1 = " service="
            r0.append(r1)
            java.lang.String r1 = r2.f9120f
            r0.append(r1)
            java.lang.String r1 = " IMediaSession="
            r0.append(r1)
            android.os.IBinder r1 = r2.f9122h
            r0.append(r1)
            java.lang.String r1 = " extras="
            r0.append(r1)
            android.os.Bundle r2 = r2.f9123i
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // J4.w4.a
    public final android.os.Bundle u() {
            r1 = this;
            android.os.Bundle r0 = new android.os.Bundle
            android.os.Bundle r1 = r1.f9123i
            r0.<init>(r1)
            return r0
    }

    @Override // J4.w4.a
    public final java.lang.String v() {
            r0 = this;
            java.lang.String r0 = r0.f9119e
            return r0
    }

    @Override // J4.w4.a
    public final java.lang.Object w() {
            r0 = this;
            android.os.IBinder r0 = r0.f9122h
            return r0
    }

    @Override // J4.w4.a
    public final java.lang.String x() {
            r0 = this;
            java.lang.String r0 = r0.f9120f
            return r0
    }

    @Override // J4.w4.a
    public final int y() {
            r0 = this;
            int r0 = r0.f9118d
            return r0
    }

    @Override // J4.w4.a
    public final android.os.Bundle z() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = J4.x4.f9106k
            int r2 = r3.f9115a
            r0.putInt(r1, r2)
            java.lang.String r1 = J4.x4.l
            int r2 = r3.f9116b
            r0.putInt(r1, r2)
            java.lang.String r1 = J4.x4.f9107m
            int r2 = r3.f9117c
            r0.putInt(r1, r2)
            java.lang.String r1 = J4.x4.f9108n
            java.lang.String r2 = r3.f9119e
            r0.putString(r1, r2)
            java.lang.String r1 = J4.x4.f9109o
            java.lang.String r2 = r3.f9120f
            r0.putString(r1, r2)
            java.lang.String r1 = J4.x4.f9111q
            android.os.IBinder r2 = r3.f9122h
            r0.putBinder(r1, r2)
            java.lang.String r1 = J4.x4.f9110p
            android.content.ComponentName r2 = r3.f9121g
            r0.putParcelable(r1, r2)
            java.lang.String r1 = J4.x4.f9112r
            android.os.Bundle r2 = r3.f9123i
            r0.putBundle(r1, r2)
            java.lang.String r1 = J4.x4.f9113s
            int r2 = r3.f9118d
            r0.putInt(r1, r2)
            android.media.session.MediaSession$Token r3 = r3.f9124j
            if (r3 == 0) goto L4d
            java.lang.String r1 = J4.x4.f9114t
            r0.putParcelable(r1, r3)
        L4d:
            return r0
    }
}
