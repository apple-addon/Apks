package p509z3;

/* JADX INFO: renamed from: z3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7043f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p509z3.C7043f f86736i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.String f86737j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.lang.String f86738k = null;
    public static final java.lang.String l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.lang.String f86739m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final java.lang.String f86740n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final java.lang.String f86741o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final java.lang.String f86742p = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f86748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f86749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.media.AudioAttributes f86750h;

    static {
            z3.f r0 = new z3.f
            r1 = 0
            r3 = 1
            r2 = r1
            r4 = r1
            r5 = r3
            r6 = r3
            r7 = r1
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            p509z3.C7043f.f86736i = r0
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7043f.f86737j = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7043f.f86738k = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7043f.l = r0
            r0 = 3
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7043f.f86739m = r0
            r0 = 4
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7043f.f86740n = r0
            r0 = 5
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7043f.f86741o = r0
            r0 = 6
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7043f.f86742p = r0
            return
    }

    public C7043f(int r1, int r2, int r3, boolean r4, boolean r5, int r6, int r7) {
            r0 = this;
            r0.<init>()
            r0.f86743a = r1
            r0.f86744b = r2
            r0.f86745c = r3
            r0.f86746d = r6
            r0.f86747e = r7
            r0.f86748f = r4
            r0.f86749g = r5
            return
    }

    public static p509z3.C7043f a(android.os.Bundle r11) {
            java.lang.String r0 = p509z3.C7043f.f86737j
            boolean r1 = r11.containsKey(r0)
            r2 = 0
            if (r1 == 0) goto Lf
            int r0 = r11.getInt(r0)
            r4 = r0
            goto L10
        Lf:
            r4 = r2
        L10:
            java.lang.String r0 = p509z3.C7043f.f86738k
            boolean r1 = r11.containsKey(r0)
            if (r1 == 0) goto L1e
            int r0 = r11.getInt(r0)
            r5 = r0
            goto L1f
        L1e:
            r5 = r2
        L1f:
            java.lang.String r0 = p509z3.C7043f.l
            boolean r1 = r11.containsKey(r0)
            r3 = 1
            if (r1 == 0) goto L2e
            int r0 = r11.getInt(r0)
            r6 = r0
            goto L2f
        L2e:
            r6 = r3
        L2f:
            java.lang.String r0 = p509z3.C7043f.f86739m
            boolean r1 = r11.containsKey(r0)
            if (r1 == 0) goto L3d
            int r0 = r11.getInt(r0)
            r9 = r0
            goto L3e
        L3d:
            r9 = r3
        L3e:
            java.lang.String r0 = p509z3.C7043f.f86740n
            boolean r1 = r11.containsKey(r0)
            if (r1 == 0) goto L4c
            int r0 = r11.getInt(r0)
            r10 = r0
            goto L4d
        L4c:
            r10 = r2
        L4d:
            java.lang.String r0 = p509z3.C7043f.f86741o
            boolean r1 = r11.containsKey(r0)
            if (r1 == 0) goto L59
            boolean r2 = r11.getBoolean(r0)
        L59:
            r7 = r2
            java.lang.String r0 = p509z3.C7043f.f86742p
            boolean r1 = r11.containsKey(r0)
            if (r1 == 0) goto L66
            boolean r3 = r11.getBoolean(r0)
        L66:
            r8 = r3
            z3.f r3 = new z3.f
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r3
    }

    @android.annotation.SuppressLint({"WrongConstant"})
    public static p509z3.C7043f b(android.media.AudioAttributes r8) {
            int r1 = r8.getContentType()
            int r2 = r8.getFlags()
            int r3 = r8.getUsage()
            int r0 = android.os.Build.VERSION.SDK_INT
            int r6 = r8.getAllowedCapturePolicy()
            boolean r5 = r8.areHapticChannelsMuted()
            r4 = 32
            if (r0 < r4) goto L25
            int r0 = p509z3.C7039b.a(r8)
            boolean r8 = p509z3.C7040c.a(r8)
            r4 = r8
            r7 = r0
            goto L28
        L25:
            r0 = 0
            r4 = r0
            r7 = r4
        L28:
            z3.f r0 = new z3.f
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public final android.media.AudioAttributes c() {
            r3 = this;
            android.media.AudioAttributes r0 = r3.f86750h
            if (r0 != 0) goto L3b
            android.media.AudioAttributes$Builder r0 = new android.media.AudioAttributes$Builder
            r0.<init>()
            int r1 = r3.f86743a
            android.media.AudioAttributes$Builder r0 = r0.setContentType(r1)
            int r1 = r3.f86744b
            android.media.AudioAttributes$Builder r0 = r0.setFlags(r1)
            int r1 = r3.f86745c
            android.media.AudioAttributes$Builder r0 = r0.setUsage(r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            int r2 = r3.f86746d
            r0.setAllowedCapturePolicy(r2)
            boolean r2 = r3.f86749g
            r0.setHapticChannelsMuted(r2)
            r2 = 32
            if (r1 < r2) goto L35
            int r1 = r3.f86747e
            p509z3.C7042e.a(r0, r1)
            boolean r1 = r3.f86748f
            p509z3.C7041d.a(r0, r1)
        L35:
            android.media.AudioAttributes r0 = r0.build()
            r3.f86750h = r0
        L3b:
            android.media.AudioAttributes r3 = r3.f86750h
            return r3
    }

    public final android.os.Bundle d() {
            r4 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            int r1 = r4.f86743a
            if (r1 == 0) goto Le
            java.lang.String r2 = p509z3.C7043f.f86737j
            r0.putInt(r2, r1)
        Le:
            int r1 = r4.f86744b
            if (r1 == 0) goto L17
            java.lang.String r2 = p509z3.C7043f.f86738k
            r0.putInt(r2, r1)
        L17:
            r1 = 1
            int r2 = r4.f86745c
            if (r2 == r1) goto L21
            java.lang.String r3 = p509z3.C7043f.l
            r0.putInt(r3, r2)
        L21:
            int r2 = r4.f86746d
            if (r2 == r1) goto L2a
            java.lang.String r1 = p509z3.C7043f.f86739m
            r0.putInt(r1, r2)
        L2a:
            int r1 = r4.f86747e
            if (r1 == 0) goto L33
            java.lang.String r2 = p509z3.C7043f.f86740n
            r0.putInt(r2, r1)
        L33:
            boolean r1 = r4.f86748f
            if (r1 == 0) goto L3c
            java.lang.String r2 = p509z3.C7043f.f86741o
            r0.putBoolean(r2, r1)
        L3c:
            boolean r4 = r4.f86749g
            if (r4 != 0) goto L45
            java.lang.String r1 = p509z3.C7043f.f86742p
            r0.putBoolean(r1, r4)
        L45:
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L3d
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<z3.f> r3 = p509z3.C7043f.class
            if (r3 == r2) goto L10
            goto L3d
        L10:
            z3.f r5 = (p509z3.C7043f) r5
            int r2 = r4.f86743a
            int r3 = r5.f86743a
            if (r2 != r3) goto L3d
            int r2 = r4.f86744b
            int r3 = r5.f86744b
            if (r2 != r3) goto L3d
            int r2 = r4.f86745c
            int r3 = r5.f86745c
            if (r2 != r3) goto L3d
            int r2 = r4.f86746d
            int r3 = r5.f86746d
            if (r2 != r3) goto L3d
            int r2 = r4.f86747e
            int r3 = r5.f86747e
            if (r2 != r3) goto L3d
            boolean r2 = r4.f86748f
            boolean r3 = r5.f86748f
            if (r2 != r3) goto L3d
            boolean r4 = r4.f86749g
            boolean r5 = r5.f86749g
            if (r4 != r5) goto L3d
            return r0
        L3d:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r2.f86743a
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f86744b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f86745c
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f86746d
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f86747e
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.f86748f
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r2 = r2.f86749g
            int r0 = r0 + r2
            return r0
    }
}
