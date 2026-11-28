package J4;

/* JADX INFO: renamed from: J4.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1468u<V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f9018g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f9019h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.String f9020i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.String f9021j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.lang.String f9022k = null;
    public static final java.lang.String l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f9025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J4.A1.a f9027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J4.t4 f9028f;

    static {
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.C1468u.f9018g = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.C1468u.f9019h = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.C1468u.f9020i = r0
            r0 = 3
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.C1468u.f9021j = r0
            r0 = 4
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.C1468u.f9022k = r0
            r0 = 5
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.C1468u.l = r0
            return
    }

    public C1468u(int r1, long r2, J4.A1.a r4, J4.t4 r5, V r6, int r7) {
            r0 = this;
            r0.<init>()
            r0.f9023a = r1
            r0.f9024b = r2
            r0.f9027e = r4
            r0.f9028f = r5
            r0.f9025c = r6
            r0.f9026d = r7
            return
    }

    public static J4.C1468u a(int r11, android.os.Bundle r12) {
            r0 = 1
            java.lang.String r1 = J4.C1468u.f9018g
            r2 = 0
            int r4 = r12.getInt(r1, r2)
            java.lang.String r1 = J4.C1468u.f9019h
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r5 = r12.getLong(r1, r5)
            java.lang.String r1 = J4.C1468u.f9020i
            android.os.Bundle r1 = r12.getBundle(r1)
            r3 = 0
            if (r1 != 0) goto L1d
            r7 = r3
            goto L22
        L1d:
            J4.A1$a r1 = J4.A1.a.a(r1)
            r7 = r1
        L22:
            java.lang.String r1 = J4.C1468u.l
            android.os.Bundle r1 = r12.getBundle(r1)
            if (r1 == 0) goto L30
            J4.t4 r1 = J4.t4.a(r1)
        L2e:
            r8 = r1
            goto L39
        L30:
            if (r4 == 0) goto L38
            J4.t4 r1 = new J4.t4
            r1.<init>(r4)
            goto L2e
        L38:
            r8 = r3
        L39:
            java.lang.String r1 = J4.C1468u.f9022k
            int r10 = r12.getInt(r1)
            if (r10 == r0) goto L81
            r1 = 2
            java.lang.String r9 = J4.C1468u.f9021j
            if (r10 == r1) goto L83
            r1 = 3
            if (r10 == r1) goto L53
            r11 = 4
            if (r10 != r11) goto L4d
            goto L81
        L4d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>()
            throw r11
        L53:
            android.os.IBinder r12 = r12.getBinder(r9)
            if (r12 != 0) goto L5a
            goto L81
        L5a:
            Uf.E r12 = p509z3.BinderC7046i.a(r12)
            Uf.E$b r1 = Uf.E.f22670b
            Uf.E$a r1 = new Uf.E$a
            r1.<init>()
        L65:
            int r3 = r12.size()
            if (r2 >= r3) goto L7d
            java.lang.Object r3 = r12.get(r2)
            android.os.Bundle r3 = (android.os.Bundle) r3
            r3.getClass()
            z3.w r3 = p509z3.C7059w.b(r11, r3)
            r1.c(r3)
            int r2 = r2 + r0
            goto L65
        L7d:
            Uf.l0 r3 = r1.g()
        L81:
            r9 = r3
            goto L8f
        L83:
            android.os.Bundle r12 = r12.getBundle(r9)
            if (r12 != 0) goto L8a
            goto L81
        L8a:
            z3.w r3 = p509z3.C7059w.b(r11, r12)
            goto L81
        L8f:
            J4.u r3 = new J4.u
            r3.<init>(r4, r5, r7, r8, r9, r10)
            return r3
    }

    @android.annotation.SuppressLint({"WrongConstant"})
    public static <V> J4.C1468u<V> b(int r8) {
            J4.t4 r5 = new J4.t4
            java.lang.String r0 = "no error message provided"
            android.os.Bundle r1 = android.os.Bundle.EMPTY
            r5.<init>(r0, r8, r1)
            J4.u r0 = new J4.u
            int r1 = r5.f9015a
            long r2 = android.os.SystemClock.elapsedRealtime()
            r7 = 4
            r4 = 0
            r6 = 0
            r0.<init>(r1, r2, r4, r5, r6, r7)
            return r0
    }

    public static J4.C1468u<p509z3.C7059w> c(p509z3.C7059w r8, J4.A1.a r9) {
            e(r8)
            J4.u r0 = new J4.u
            long r2 = android.os.SystemClock.elapsedRealtime()
            r5 = 0
            r7 = 2
            r1 = 0
            r6 = r8
            r4 = r9
            r0.<init>(r1, r2, r4, r5, r6, r7)
            return r0
    }

    public static J4.C1468u<Uf.E<p509z3.C7059w>> d(java.util.List<p509z3.C7059w> r10, J4.A1.a r11) {
            java.util.Iterator r0 = r10.iterator()
        L4:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L14
            java.lang.Object r1 = r0.next()
            z3.w r1 = (p509z3.C7059w) r1
            e(r1)
            goto L4
        L14:
            J4.u r2 = new J4.u
            long r4 = android.os.SystemClock.elapsedRealtime()
            Uf.E r8 = Uf.E.y(r10)
            r9 = 3
            r3 = 0
            r7 = 0
            r6 = r11
            r2.<init>(r3, r4, r6, r7, r8, r9)
            return r2
    }

    public static void e(p509z3.C7059w r4) {
            java.lang.String r0 = r4.f86989a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "mediaId must not be empty"
            F3.m.m(r2, r0)
            z3.y r4 = r4.f86992d
            java.lang.Boolean r0 = r4.f87185r
            r2 = 0
            if (r0 == 0) goto L16
            r0 = r1
            goto L17
        L16:
            r0 = r2
        L17:
            java.lang.String r3 = "mediaMetadata must specify isBrowsable"
            F3.m.m(r3, r0)
            java.lang.Boolean r4 = r4.f87186s
            if (r4 == 0) goto L21
            goto L22
        L21:
            r1 = r2
        L22:
            java.lang.String r4 = "mediaMetadata must specify isPlayable"
            F3.m.m(r4, r1)
            return
    }
}
