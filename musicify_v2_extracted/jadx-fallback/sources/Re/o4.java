package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o4 extends Re.AbstractC2002x1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.String[] f18042j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.lang.String[] f18043k = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.security.SecureRandom f18044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f18045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z4.a.C0313a f18047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.Boolean f18048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.Integer f18049h;

    static {
            java.lang.String r0 = "google_"
            java.lang.String r1 = "ga_"
            java.lang.String r2 = "firebase_"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            Re.o4.f18042j = r0
            java.lang.String r0 = "_err"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            Re.o4.f18043k = r0
            return
    }

    public o4(Re.R0 r3) {
            r2 = this;
            r2.<init>(r3)
            r3 = 0
            r2.f18049h = r3
            java.util.concurrent.atomic.AtomicLong r3 = new java.util.concurrent.atomic.AtomicLong
            r0 = 0
            r3.<init>(r0)
            r2.f18045d = r3
            return
    }

    public static void A(Re.n4 r2, java.lang.String r3, int r4, java.lang.String r5, java.lang.String r6, int r7) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            d0(r4, r0)
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 != 0) goto L17
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            if (r1 != 0) goto L17
            r0.putString(r5, r6)
        L17:
            r5 = 6
            if (r4 == r5) goto L20
            r5 = 7
            if (r4 == r5) goto L20
            r5 = 2
            if (r4 != r5) goto L26
        L20:
            java.lang.String r4 = "_el"
            long r5 = (long) r7
            r0.putLong(r4, r5)
        L26:
            java.lang.String r4 = "_err"
            r2.p(r3, r4, r0)
            return
    }

    public static void B(android.os.Bundle r1, int r2, java.lang.String r3, java.lang.Object r4) {
            boolean r2 = d0(r2, r1)
            if (r2 == 0) goto L2a
            r2 = 40
            r0 = 1
            java.lang.String r2 = x(r2, r3, r0)
            java.lang.String r3 = "_ev"
            r1.putString(r3, r2)
            if (r4 == 0) goto L2a
            boolean r2 = r4 instanceof java.lang.String
            if (r2 != 0) goto L1c
            boolean r2 = r4 instanceof java.lang.CharSequence
            if (r2 == 0) goto L2a
        L1c:
            java.lang.String r2 = java.lang.String.valueOf(r4)
            int r2 = r2.length()
            long r2 = (long) r2
            java.lang.String r4 = "_el"
            r1.putLong(r4, r2)
        L2a:
            return
    }

    public static boolean R(android.content.Context r4) {
            p283ne.C5538m.h(r4)
            r0 = 0
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1e
            if (r1 != 0) goto Lb
            goto L1e
        Lb:
            android.content.ComponentName r2 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1e
            java.lang.String r3 = "com.google.android.gms.measurement.AppMeasurementReceiver"
            r2.<init>(r4, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1e
            android.content.pm.ActivityInfo r4 = r1.getReceiverInfo(r2, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1e
            if (r4 == 0) goto L1e
            boolean r4 = r4.enabled     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1e
            if (r4 == 0) goto L1e
            r4 = 1
            return r4
        L1e:
            return r0
    }

    public static boolean S(android.content.Intent r1) {
            java.lang.String r0 = "android.intent.extra.REFERRER_NAME"
            java.lang.String r1 = r1.getStringExtra(r0)
            java.lang.String r0 = "android-app://com.google.android.googlequicksearchbox/https/www.google.com"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L21
            java.lang.String r0 = "https://www.google.com"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L21
            java.lang.String r0 = "android-app://com.google.appcrawler"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L1f
            goto L21
        L1f:
            r1 = 0
            return r1
        L21:
            r1 = 1
            return r1
    }

    public static boolean T(java.lang.Object r1) {
            boolean r0 = r1 instanceof android.os.Parcelable[]
            if (r0 != 0) goto Lf
            boolean r0 = r1 instanceof java.util.ArrayList
            if (r0 != 0) goto Lf
            boolean r1 = r1 instanceof android.os.Bundle
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public static boolean V(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L16
            if (r1 != 0) goto L16
            p283ne.C5538m.h(r2)
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L59
            goto L5b
        L16:
            if (r0 == 0) goto L34
            if (r1 == 0) goto L34
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 != 0) goto L2d
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            if (r2 != 0) goto L2d
            boolean r2 = r4.equals(r5)
            if (r2 != 0) goto L59
            goto L5b
        L2d:
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            if (r2 != 0) goto L59
            goto L5b
        L34:
            if (r0 != 0) goto L4c
            if (r1 == 0) goto L4c
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            if (r2 == 0) goto L3f
            goto L59
        L3f:
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 != 0) goto L5b
            boolean r2 = r4.equals(r5)
            if (r2 != 0) goto L59
            goto L5b
        L4c:
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 != 0) goto L5b
            boolean r2 = r4.equals(r5)
            if (r2 != 0) goto L59
            goto L5b
        L59:
            r2 = 0
            return r2
        L5b:
            r2 = 1
            return r2
    }

    public static boolean W(java.lang.String r4, java.lang.String[] r5) {
            p283ne.C5538m.h(r5)
            int r0 = r5.length
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L15
            r3 = r5[r2]
            boolean r3 = java.util.Objects.equals(r4, r3)
            if (r3 == 0) goto L12
            r4 = 1
            return r4
        L12:
            int r2 = r2 + 1
            goto L6
        L15:
            return r1
    }

    public static byte[] Y(android.os.Parcelable r2) {
            if (r2 != 0) goto L4
            r2 = 0
            return r2
        L4:
            android.os.Parcel r0 = android.os.Parcel.obtain()
            r1 = 0
            r2.writeToParcel(r0, r1)     // Catch: java.lang.Throwable -> L14
            byte[] r2 = r0.marshall()     // Catch: java.lang.Throwable -> L14
            r0.recycle()
            return r2
        L14:
            r2 = move-exception
            r0.recycle()
            throw r2
    }

    public static java.util.ArrayList<android.os.Bundle> c0(java.util.List<Re.C1926i> r6) {
            if (r6 != 0) goto L9
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 0
            r6.<init>(r0)
            return r6
        L9:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r6.size()
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
        L16:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto Lc5
            java.lang.Object r1 = r6.next()
            Re.i r1 = (Re.C1926i) r1
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = r1.f17866a
            java.lang.String r4 = "app_id"
            r2.putString(r4, r3)
            java.lang.String r3 = "origin"
            java.lang.String r4 = r1.f17867b
            r2.putString(r3, r4)
            java.lang.String r3 = "creation_timestamp"
            long r4 = r1.f17869d
            r2.putLong(r3, r4)
            Re.i4 r3 = r1.f17868c
            java.lang.String r3 = r3.f17890b
            java.lang.String r4 = "name"
            r2.putString(r4, r3)
            Re.i4 r3 = r1.f17868c
            java.lang.Object r3 = r3.a()
            p283ne.C5538m.h(r3)
            B3.h.t(r2, r3)
            java.lang.String r3 = "active"
            boolean r4 = r1.f17870e
            r2.putBoolean(r3, r4)
            java.lang.String r3 = r1.f17871f
            if (r3 == 0) goto L61
            java.lang.String r4 = "trigger_event_name"
            r2.putString(r4, r3)
        L61:
            Re.G r3 = r1.f17872g
            if (r3 == 0) goto L79
            java.lang.String r4 = r3.f17259a
            java.lang.String r5 = "timed_out_event_name"
            r2.putString(r5, r4)
            Re.F r3 = r3.f17260b
            if (r3 == 0) goto L79
            android.os.Bundle r3 = r3.b0()
            java.lang.String r4 = "timed_out_event_params"
            r2.putBundle(r4, r3)
        L79:
            java.lang.String r3 = "trigger_timeout"
            long r4 = r1.f17873h
            r2.putLong(r3, r4)
            Re.G r3 = r1.f17874j
            if (r3 == 0) goto L98
            java.lang.String r4 = r3.f17259a
            java.lang.String r5 = "triggered_event_name"
            r2.putString(r5, r4)
            Re.F r3 = r3.f17260b
            if (r3 == 0) goto L98
            android.os.Bundle r3 = r3.b0()
            java.lang.String r4 = "triggered_event_params"
            r2.putBundle(r4, r3)
        L98:
            Re.i4 r3 = r1.f17868c
            long r3 = r3.f17891c
            java.lang.String r5 = "triggered_timestamp"
            r2.putLong(r5, r3)
            java.lang.String r3 = "time_to_live"
            long r4 = r1.f17875k
            r2.putLong(r3, r4)
            Re.G r1 = r1.l
            if (r1 == 0) goto Lc0
            java.lang.String r3 = r1.f17259a
            java.lang.String r4 = "expired_event_name"
            r2.putString(r4, r3)
            Re.F r1 = r1.f17260b
            if (r1 == 0) goto Lc0
            android.os.Bundle r1 = r1.b0()
            java.lang.String r3 = "expired_event_params"
            r2.putBundle(r3, r1)
        Lc0:
            r0.add(r2)
            goto L16
        Lc5:
            return r0
    }

    public static boolean d0(int r6, android.os.Bundle r7) {
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "_err"
            long r2 = r7.getLong(r1)
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L16
            long r2 = (long) r6
            r7.putLong(r1, r2)
            r6 = 1
            return r6
        L16:
            return r0
    }

    public static boolean e0(android.content.Context r4) {
            java.lang.String r0 = "com.google.android.gms.measurement.AppMeasurementJobService"
            r1 = 0
            android.content.pm.PackageManager r2 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b
            if (r2 != 0) goto La
            goto L1b
        La:
            android.content.ComponentName r3 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b
            r3.<init>(r4, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b
            android.content.pm.ServiceInfo r4 = r2.getServiceInfo(r3, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b
            if (r4 == 0) goto L1b
            boolean r4 = r4.enabled     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b
            if (r4 == 0) goto L1b
            r4 = 1
            return r4
        L1b:
            return r1
    }

    public static boolean j0(java.lang.String r2) {
            Re.S<java.lang.String> r0 = Re.I.f17393p0
            r1 = 0
            java.lang.Object r0 = r0.a(r1)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "*"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L24
            java.lang.String r1 = ","
            java.lang.String[] r0 = r0.split(r1)
            java.util.List r0 = java.util.Arrays.asList(r0)
            boolean r2 = r0.contains(r2)
            if (r2 == 0) goto L22
            goto L24
        L22:
            r2 = 0
            return r2
        L24:
            r2 = 1
            return r2
    }

    public static boolean m0(java.lang.String r1) {
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L10
            java.lang.String r0 = "_"
            boolean r1 = r1.startsWith(r0)
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public static boolean o0(java.lang.String r3) {
            p283ne.C5538m.e(r3)
            r0 = 0
            char r1 = r3.charAt(r0)
            r2 = 95
            if (r1 != r2) goto L16
            java.lang.String r1 = "_ep"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L15
            goto L16
        L15:
            return r0
        L16:
            r3 = 1
            return r3
    }

    public static long p(Re.F r5) {
            r0 = 0
            if (r5 != 0) goto L5
            return r0
        L5:
            android.os.Bundle r5 = r5.f17241a
            java.util.Set r2 = r5.keySet()
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L29
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r3 = r5.get(r3)
            boolean r4 = r3 instanceof android.os.Parcelable[]
            if (r4 == 0) goto Lf
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            int r3 = r3.length
            long r3 = (long) r3
            long r0 = r0 + r3
            goto Lf
        L29:
            return r0
    }

    public static int p0(java.lang.String r1) {
            java.lang.String r0 = "_ldl"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lb
            r1 = 2048(0x800, float:2.87E-42)
            return r1
        Lb:
            java.lang.String r0 = "_id"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L16
            r1 = 256(0x100, float:3.59E-43)
            return r1
        L16:
            java.lang.String r0 = "_lgclid"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L21
            r1 = 100
            return r1
        L21:
            r1 = 36
            return r1
    }

    public static long q(byte[] r8) {
            p283ne.C5538m.h(r8)
            int r0 = r8.length
            if (r0 <= 0) goto L21
            int r0 = r8.length
            int r0 = r0 + (-1)
            r1 = 0
            r2 = 0
        Lc:
            if (r0 < 0) goto L20
            int r4 = r8.length
            int r4 = r4 + (-8)
            if (r0 < r4) goto L20
            r4 = r8[r0]
            long r4 = (long) r4
            r6 = 255(0xff, double:1.26E-321)
            long r4 = r4 & r6
            long r4 = r4 << r1
            long r2 = r2 + r4
            int r1 = r1 + 8
            int r0 = r0 + (-1)
            goto Lc
        L20:
            return r2
        L21:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
    }

    public static java.security.MessageDigest u0() {
            r0 = 0
        L1:
            r1 = 2
            if (r0 >= r1) goto L10
            java.lang.String r1 = "MD5"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: java.security.NoSuchAlgorithmException -> Ld
            if (r1 == 0) goto Ld
            return r1
        Ld:
            int r0 = r0 + 1
            goto L1
        L10:
            r0 = 0
            return r0
    }

    public static android.os.Bundle v(java.util.List<Re.i4> r4) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            if (r4 != 0) goto L8
            goto L3a
        L8:
            java.util.Iterator r4 = r4.iterator()
        Lc:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L3a
            java.lang.Object r1 = r4.next()
            Re.i4 r1 = (Re.i4) r1
            java.lang.String r2 = r1.f17893e
            java.lang.String r3 = r1.f17890b
            if (r2 == 0) goto L22
            r0.putString(r3, r2)
            goto Lc
        L22:
            java.lang.Long r2 = r1.f17892d
            if (r2 == 0) goto L2e
            long r1 = r2.longValue()
            r0.putLong(r3, r1)
            goto Lc
        L2e:
            java.lang.Double r1 = r1.f17895g
            if (r1 == 0) goto Lc
            double r1 = r1.doubleValue()
            r0.putDouble(r3, r1)
            goto Lc
        L3a:
            return r0
    }

    public static java.lang.String x(int r2, java.lang.String r3, boolean r4) {
            if (r3 != 0) goto L3
            goto L1f
        L3:
            int r0 = r3.length()
            r1 = 0
            int r0 = r3.codePointCount(r1, r0)
            if (r0 <= r2) goto L21
            if (r4 == 0) goto L1f
            int r2 = r3.offsetByCodePoints(r1, r2)
            java.lang.String r2 = r3.substring(r1, r2)
            java.lang.String r3 = "..."
            java.lang.String r2 = A.c.d(r2, r3)
            return r2
        L1f:
            r2 = 0
            return r2
        L21:
            return r3
    }

    public static void z(Re.D2 r4, android.os.Bundle r5, boolean r6) {
            java.lang.String r0 = "_si"
            java.lang.String r1 = "_sn"
            java.lang.String r2 = "_sc"
            if (r5 == 0) goto L2e
            if (r4 == 0) goto L2e
            boolean r3 = r5.containsKey(r2)
            if (r3 == 0) goto L12
            if (r6 == 0) goto L2e
        L12:
            java.lang.String r6 = r4.f17225a
            if (r6 == 0) goto L1a
            r5.putString(r1, r6)
            goto L1d
        L1a:
            r5.remove(r1)
        L1d:
            java.lang.String r6 = r4.f17226b
            if (r6 == 0) goto L25
            r5.putString(r2, r6)
            goto L28
        L25:
            r5.remove(r2)
        L28:
            long r1 = r4.f17227c
            r5.putLong(r0, r1)
            return
        L2e:
            if (r5 == 0) goto L3d
            if (r4 != 0) goto L3d
            if (r6 == 0) goto L3d
            r5.remove(r1)
            r5.remove(r2)
            r5.remove(r0)
        L3d:
            return
    }

    public final void C(android.os.Bundle r6, long r7) {
            r5 = this;
            java.lang.String r0 = "_et"
            long r1 = r6.getLong(r0)
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L1b
            Re.m0 r5 = r5.j()
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            Re.o0 r5 = r5.f17994j
            java.lang.String r4 = "Params already contained engagement"
            r5.a(r3, r4)
        L1b:
            long r7 = r7 + r1
            r6.putLong(r0, r7)
            return
    }

    public final void D(android.os.Bundle r5, android.os.Bundle r6) {
            r4 = this;
            if (r6 != 0) goto L3
            goto L29
        L3:
            java.util.Set r0 = r6.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = r5.containsKey(r1)
            if (r2 != 0) goto Lb
            Re.o4 r2 = r4.e()
            java.lang.Object r3 = r6.get(r1)
            r2.E(r5, r1, r3)
            goto Lb
        L29:
            return
    }

    public final void E(android.os.Bundle r3, java.lang.String r4, java.lang.Object r5) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L56
        L3:
            boolean r0 = r5 instanceof java.lang.Long
            if (r0 == 0) goto L11
            java.lang.Long r5 = (java.lang.Long) r5
            long r0 = r5.longValue()
            r3.putLong(r4, r0)
            return
        L11:
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto L1d
            java.lang.String r2 = java.lang.String.valueOf(r5)
            r3.putString(r4, r2)
            return
        L1d:
            boolean r0 = r5 instanceof java.lang.Double
            if (r0 == 0) goto L2b
            java.lang.Double r5 = (java.lang.Double) r5
            double r0 = r5.doubleValue()
            r3.putDouble(r4, r0)
            return
        L2b:
            boolean r0 = r5 instanceof android.os.Bundle[]
            if (r0 == 0) goto L35
            android.os.Bundle[] r5 = (android.os.Bundle[]) r5
            r3.putParcelableArray(r4, r5)
            return
        L35:
            if (r4 == 0) goto L56
            if (r5 == 0) goto L42
            java.lang.Class r3 = r5.getClass()
            java.lang.String r3 = r3.getSimpleName()
            goto L43
        L42:
            r3 = 0
        L43:
            Re.m0 r5 = r2.j()
            Re.R0 r2 = r2.f18141a
            Re.f0 r2 = r2.f17603y
            java.lang.String r2 = r2.f(r4)
            Re.o0 r4 = r5.l
            java.lang.String r5 = "Not putting event parameter. Invalid value type. name, type"
            r4.c(r5, r2, r3)
        L56:
            return
    }

    public final void F(com.google.android.gms.internal.measurement.InterfaceC4665p0 r2, int r3) {
            r1 = this;
            java.lang.String r0 = "r"
            android.os.Bundle r3 = F9.f.b(r3, r0)
            r2.o(r3)     // Catch: android.os.RemoteException -> La
            return
        La:
            r2 = move-exception
            Re.R0 r1 = r1.f18141a
            Re.m0 r1 = r1.f17600j
            Re.R0.h(r1)
            java.lang.String r3 = "Error returning int value to wrapper"
            Re.o0 r1 = r1.f17994j
            r1.a(r2, r3)
            return
    }

    public final void G(com.google.android.gms.internal.measurement.InterfaceC4665p0 r3, long r4) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "r"
            r0.putLong(r1, r4)
            r3.o(r0)     // Catch: android.os.RemoteException -> Le
            return
        Le:
            r3 = move-exception
            Re.R0 r2 = r2.f18141a
            Re.m0 r2 = r2.f17600j
            Re.R0.h(r2)
            java.lang.String r4 = "Error returning long value to wrapper"
            Re.o0 r2 = r2.f17994j
            r2.a(r3, r4)
            return
    }

    public final void H(com.google.android.gms.internal.measurement.InterfaceC4665p0 r1, android.os.Bundle r2) {
            r0 = this;
            r1.o(r2)     // Catch: android.os.RemoteException -> L4
            return
        L4:
            r1 = move-exception
            Re.R0 r0 = r0.f18141a
            Re.m0 r0 = r0.f17600j
            Re.R0.h(r0)
            java.lang.String r2 = "Error returning bundle value to wrapper"
            Re.o0 r0 = r0.f17994j
            r0.a(r1, r2)
            return
    }

    public final void I(com.google.android.gms.internal.measurement.InterfaceC4665p0 r3, java.util.ArrayList<android.os.Bundle> r4) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "r"
            r0.putParcelableArrayList(r1, r4)
            r3.o(r0)     // Catch: android.os.RemoteException -> Le
            return
        Le:
            r3 = move-exception
            Re.R0 r2 = r2.f18141a
            Re.m0 r2 = r2.f17600j
            Re.R0.h(r2)
            java.lang.String r4 = "Error returning bundle list to wrapper"
            Re.o0 r2 = r2.f17994j
            r2.a(r3, r4)
            return
    }

    public final void J(com.google.android.gms.internal.measurement.InterfaceC4665p0 r3, boolean r4) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "r"
            r0.putBoolean(r1, r4)
            r3.o(r0)     // Catch: android.os.RemoteException -> Le
            return
        Le:
            r3 = move-exception
            Re.R0 r2 = r2.f18141a
            Re.m0 r2 = r2.f17600j
            Re.R0.h(r2)
            java.lang.String r4 = "Error returning boolean value to wrapper"
            Re.o0 r2 = r2.f17994j
            r2.a(r3, r4)
            return
    }

    public final void K(com.google.android.gms.internal.measurement.InterfaceC4665p0 r3, byte[] r4) {
            r2 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "r"
            r0.putByteArray(r1, r4)
            r3.o(r0)     // Catch: android.os.RemoteException -> Le
            return
        Le:
            r3 = move-exception
            Re.R0 r2 = r2.f18141a
            Re.m0 r2 = r2.f17600j
            Re.R0.h(r2)
            java.lang.String r4 = "Error returning byte array to wrapper"
            Re.o0 r2 = r2.f17994j
            r2.a(r3, r4)
            return
    }

    public final void L(java.lang.String r5, double r6) {
            r4 = this;
            Re.R0 r0 = r4.f18141a
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 == 0) goto L9
            goto L59
        L9:
            r1 = 0
            android.content.Context r2 = r0.f17583a     // Catch: java.lang.RuntimeException -> L29
            java.lang.String r3 = "google.analytics.deferred.deeplink.prefs"
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r3, r1)     // Catch: java.lang.RuntimeException -> L29
            android.content.SharedPreferences$Editor r2 = r2.edit()     // Catch: java.lang.RuntimeException -> L29
            java.lang.String r3 = "deeplink"
            r2.putString(r3, r5)     // Catch: java.lang.RuntimeException -> L29
            java.lang.String r5 = "timestamp"
            long r6 = java.lang.Double.doubleToRawLongBits(r6)     // Catch: java.lang.RuntimeException -> L29
            r2.putLong(r5, r6)     // Catch: java.lang.RuntimeException -> L29
            boolean r1 = r2.commit()     // Catch: java.lang.RuntimeException -> L29
            goto L35
        L29:
            r5 = move-exception
            Re.m0 r4 = r4.j()
            java.lang.String r6 = "Failed to persist Deferred Deep Link. exception"
            Re.o0 r4 = r4.f17991f
            r4.a(r5, r6)
        L35:
            if (r1 == 0) goto L59
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r5 = "android.google.analytics.action.DEEPLINK_ACTION"
            r4.<init>(r5)
            android.content.Context r5 = r0.f17583a
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 34
            if (r6 >= r7) goto L4a
            r5.sendBroadcast(r4)
            return
        L4a:
            android.app.BroadcastOptions r6 = p104ee.l.a()
            android.app.BroadcastOptions r6 = p104ee.m.a(r6)
            android.os.Bundle r6 = p104ee.n.a(r6)
            p104ee.o.b(r5, r4, r6)
        L59:
            return
    }

    public final void M(java.lang.String r2, com.google.android.gms.internal.measurement.InterfaceC4665p0 r3) {
            r1 = this;
            java.lang.String r0 = "r"
            android.os.Bundle r2 = F9.g.d(r0, r2)
            r3.o(r2)     // Catch: android.os.RemoteException -> La
            return
        La:
            r2 = move-exception
            Re.R0 r1 = r1.f18141a
            Re.m0 r1 = r1.f17600j
            Re.R0.h(r1)
            java.lang.String r3 = "Error returning string value to wrapper"
            Re.o0 r1 = r1.f17994j
            r1.a(r2, r3)
            return
    }

    public final void N(java.lang.String r18, java.lang.String r19, android.os.Bundle r20, java.util.List r21, boolean r22) {
            r17 = this;
            r0 = r17
            r1 = r18
            r4 = r20
            r5 = r21
            if (r4 != 0) goto Lc
            goto L12c
        Lc:
            Re.R0 r8 = r0.f18141a
            Re.j r2 = r8.f17595g
            Re.o4 r2 = r2.e()
            r9 = 231100000(0xdc64e60, float:1.222156E-30)
            boolean r2 = r2.Z(r9)
            r10 = 0
            if (r2 == 0) goto L22
            r2 = 35
            r11 = r2
            goto L23
        L22:
            r11 = r10
        L23:
            java.util.TreeSet r2 = new java.util.TreeSet
            java.util.Set r3 = r4.keySet()
            r2.<init>(r3)
            java.util.Iterator r12 = r2.iterator()
            r13 = r10
        L31:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L12c
            java.lang.Object r2 = r12.next()
            java.lang.String r2 = (java.lang.String) r2
            r3 = 0
            r6 = 3
            if (r5 == 0) goto L4a
            boolean r7 = r5.contains(r2)
            if (r7 != 0) goto L48
            goto L4a
        L48:
            r14 = r10
            goto L87
        L4a:
            r7 = 40
            r14 = 14
            java.lang.String r15 = "event param"
            if (r22 != 0) goto L6b
            boolean r16 = r0.i0(r15, r2)
            if (r16 != 0) goto L5b
        L58:
            r16 = r6
            goto L6d
        L5b:
            boolean r16 = r0.X(r15, r3, r3, r2)
            if (r16 != 0) goto L64
            r16 = r14
            goto L6d
        L64:
            boolean r16 = r0.Q(r7, r15, r2)
            if (r16 != 0) goto L6b
            goto L58
        L6b:
            r16 = r10
        L6d:
            if (r16 != 0) goto L85
            boolean r16 = r0.f0(r15, r2)
            if (r16 != 0) goto L77
        L75:
            r14 = r6
            goto L87
        L77:
            boolean r16 = r0.X(r15, r3, r3, r2)
            if (r16 != 0) goto L7e
            goto L87
        L7e:
            boolean r7 = r0.Q(r7, r15, r2)
            if (r7 != 0) goto L48
            goto L75
        L85:
            r14 = r16
        L87:
            if (r14 == 0) goto L95
            if (r14 != r6) goto L8c
            r3 = r2
        L8c:
            B(r4, r14, r2, r3)
            r4.remove(r2)
            r14 = r19
            goto Ld0
        L95:
            java.lang.Object r3 = r4.get(r2)
            boolean r3 = T(r3)
            if (r3 == 0) goto Laf
            Re.m0 r3 = r0.j()
            java.lang.String r6 = "Nested Bundle parameters are not allowed; discarded. event name, param name, child param name"
            Re.o0 r3 = r3.l
            r14 = r19
            r3.d(r6, r1, r14, r2)
            r3 = 22
            goto Lbc
        Laf:
            r14 = r19
            java.lang.Object r3 = r4.get(r2)
            r7 = 0
            r6 = r22
            int r3 = r0.o(r1, r2, r3, r4, r5, r6, r7)
        Lbc:
            if (r3 == 0) goto Ld4
            java.lang.String r5 = "_ev"
            boolean r5 = r5.equals(r2)
            if (r5 != 0) goto Ld4
            java.lang.Object r5 = r4.get(r2)
            B(r4, r3, r2, r5)
            r4.remove(r2)
        Ld0:
            r5 = r21
            goto L31
        Ld4:
            boolean r3 = o0(r2)
            if (r3 == 0) goto Ld0
            java.lang.String[] r3 = Re.B1.f17188e
            boolean r3 = W(r2, r3)
            if (r3 != 0) goto Ld0
            int r13 = r13 + 1
            boolean r3 = r0.Z(r9)
            Re.f0 r5 = r8.f17603y
            if (r3 != 0) goto L108
            Re.m0 r3 = r0.j()
            java.lang.String r6 = r5.c(r1)
            java.lang.String r5 = r5.b(r4)
            Re.o0 r3 = r3.f17993h
            java.lang.String r7 = "Item array not supported on client's version of Google Play Services (Android Only)"
            r3.c(r7, r6, r5)
            r3 = 23
            d0(r3, r4)
            r4.remove(r2)
            goto Ld0
        L108:
            if (r13 <= r11) goto Ld0
            Re.m0 r3 = r0.j()
            java.lang.String r6 = "Item can't contain more than "
            java.lang.String r7 = " item-scoped custom params"
            java.lang.String r6 = J3.C1358q.d(r11, r6, r7)
            java.lang.String r7 = r5.c(r1)
            java.lang.String r5 = r5.b(r4)
            Re.o0 r3 = r3.f17993h
            r3.c(r6, r7, r5)
            r3 = 28
            d0(r3, r4)
            r4.remove(r2)
            goto Ld0
        L12c:
            return
    }

    public final void O(android.os.Parcelable[] r12, int r13) {
            r11 = this;
            p283ne.C5538m.h(r12)
            int r0 = r12.length
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L63
            r3 = r12[r2]
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.util.TreeSet r4 = new java.util.TreeSet
            java.util.Set r5 = r3.keySet()
            r4.<init>(r5)
            java.util.Iterator r4 = r4.iterator()
            r5 = r1
        L1a:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L60
            java.lang.Object r6 = r4.next()
            java.lang.String r6 = (java.lang.String) r6
            boolean r7 = o0(r6)
            if (r7 == 0) goto L1a
            java.lang.String[] r7 = Re.B1.f17188e
            boolean r7 = W(r6, r7)
            if (r7 != 0) goto L1a
            int r5 = r5 + 1
            if (r5 <= r13) goto L1a
            Re.m0 r7 = r11.j()
            java.lang.String r8 = "Param can't contain more than "
            java.lang.String r9 = " item-scoped custom parameters"
            java.lang.String r8 = J3.C1358q.d(r13, r8, r9)
            Re.R0 r9 = r11.f18141a
            Re.f0 r10 = r9.f17603y
            java.lang.String r10 = r10.f(r6)
            Re.f0 r9 = r9.f17603y
            java.lang.String r9 = r9.b(r3)
            Re.o0 r7 = r7.f17993h
            r7.c(r8, r10, r9)
            r7 = 28
            d0(r7, r3)
            r3.remove(r6)
            goto L1a
        L60:
            int r2 = r2 + 1
            goto L6
        L63:
            return
    }

    public final boolean P(int r4, java.lang.Object r5, java.lang.String r6, java.lang.String r7) {
            r3 = this;
            r0 = 1
            if (r5 != 0) goto L4
            goto L52
        L4:
            boolean r1 = r5 instanceof java.lang.Long
            if (r1 != 0) goto L52
            boolean r1 = r5 instanceof java.lang.Float
            if (r1 != 0) goto L52
            boolean r1 = r5 instanceof java.lang.Integer
            if (r1 != 0) goto L52
            boolean r1 = r5 instanceof java.lang.Byte
            if (r1 != 0) goto L52
            boolean r1 = r5 instanceof java.lang.Short
            if (r1 != 0) goto L52
            boolean r1 = r5 instanceof java.lang.Boolean
            if (r1 != 0) goto L52
            boolean r1 = r5 instanceof java.lang.Double
            if (r1 == 0) goto L21
            return r0
        L21:
            boolean r1 = r5 instanceof java.lang.String
            r2 = 0
            if (r1 != 0) goto L30
            boolean r1 = r5 instanceof java.lang.Character
            if (r1 != 0) goto L30
            boolean r1 = r5 instanceof java.lang.CharSequence
            if (r1 == 0) goto L2f
            goto L30
        L2f:
            return r2
        L30:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            int r1 = r5.length()
            int r1 = r5.codePointCount(r2, r1)
            if (r1 <= r4) goto L52
            Re.m0 r3 = r3.j()
            int r4 = r5.length()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            Re.o0 r3 = r3.l
            java.lang.String r5 = "Value is too long; discarded. Value kind, name, value length"
            r3.d(r5, r6, r7, r4)
            return r2
        L52:
            return r0
    }

    public final boolean Q(int r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            r0 = 0
            if (r5 != 0) goto Lf
            Re.m0 r2 = r2.j()
            java.lang.String r3 = "Name is required and can't be null. Type"
            Re.o0 r2 = r2.f17993h
            r2.a(r4, r3)
            return r0
        Lf:
            int r1 = r5.length()
            int r1 = r5.codePointCount(r0, r1)
            if (r1 <= r3) goto L29
            Re.m0 r2 = r2.j()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            Re.o0 r2 = r2.f17993h
            java.lang.String r1 = "Name is too long. Type, maximum supported length, name"
            r2.d(r1, r4, r3, r5)
            return r0
        L29:
            r2 = 1
            return r2
    }

    public final boolean U(java.lang.String r5, java.lang.String r6) {
            r4 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            java.lang.String r1 = "^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$"
            Re.R0 r2 = r4.f18141a
            r3 = 0
            if (r0 != 0) goto L2c
            p283ne.C5538m.h(r5)
            boolean r6 = r5.matches(r1)
            if (r6 != 0) goto L4b
            java.lang.String r6 = r2.f17585b
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L60
            Re.m0 r4 = r4.j()
            Re.n0 r5 = Re.C1947m0.m(r5)
            Re.o0 r4 = r4.f17993h
            java.lang.String r6 = "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id"
            r4.a(r5, r6)
            return r3
        L2c:
            boolean r5 = android.text.TextUtils.isEmpty(r6)
            if (r5 != 0) goto L4d
            p283ne.C5538m.h(r6)
            boolean r5 = r6.matches(r1)
            if (r5 != 0) goto L4b
            Re.m0 r4 = r4.j()
            Re.n0 r5 = Re.C1947m0.m(r6)
            Re.o0 r4 = r4.f17993h
            java.lang.String r6 = "Invalid admob_app_id. Analytics disabled."
            r4.a(r5, r6)
            return r3
        L4b:
            r4 = 1
            return r4
        L4d:
            java.lang.String r5 = r2.f17585b
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 == 0) goto L60
            Re.m0 r4 = r4.j()
            java.lang.String r5 = "Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI"
            Re.o0 r4 = r4.f17993h
            r4.b(r5)
        L60:
            return r3
    }

    public final boolean X(java.lang.String r5, java.lang.String[] r6, java.lang.String[] r7, java.lang.String r8) {
            r4 = this;
            r0 = 0
            if (r8 != 0) goto Lf
            Re.m0 r4 = r4.j()
            java.lang.String r6 = "Name is required and can't be null. Type"
            Re.o0 r4 = r4.f17993h
            r4.a(r5, r6)
            return r0
        Lf:
            java.lang.String[] r1 = Re.o4.f18042j
            r2 = r0
        L12:
            r3 = 3
            if (r2 >= r3) goto L2c
            r3 = r1[r2]
            boolean r3 = r8.startsWith(r3)
            if (r3 == 0) goto L29
            Re.m0 r4 = r4.j()
            java.lang.String r6 = "Name starts with reserved prefix. Type, name"
            Re.o0 r4 = r4.f17993h
            r4.c(r6, r5, r8)
            return r0
        L29:
            int r2 = r2 + 1
            goto L12
        L2c:
            if (r6 == 0) goto L48
            boolean r6 = W(r8, r6)
            if (r6 == 0) goto L48
            if (r7 == 0) goto L3c
            boolean r6 = W(r8, r7)
            if (r6 != 0) goto L48
        L3c:
            Re.m0 r4 = r4.j()
            java.lang.String r6 = "Name is reserved. Type, name"
            Re.o0 r4 = r4.f17993h
            r4.c(r6, r5, r8)
            return r0
        L48:
            r4 = 1
            return r4
    }

    public final boolean Z(int r2) {
            r1 = this;
            Re.R0 r0 = r1.f18141a
            Re.K2 r0 = r0.s()
            java.lang.Boolean r0 = r0.f17448e
            int r1 = r1.n0()
            int r2 = r2 / 1000
            if (r1 >= r2) goto L1b
            if (r0 == 0) goto L19
            boolean r1 = r0.booleanValue()
            if (r1 != 0) goto L19
            goto L1b
        L19:
            r1 = 0
            return r1
        L1b:
            r1 = 1
            return r1
    }

    public final int a0(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "user property"
            boolean r1 = r4.f0(r0, r5)
            r2 = 6
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.String[] r1 = Re.F1.f17244b
            r3 = 0
            boolean r1 = r4.X(r0, r1, r3, r5)
            if (r1 != 0) goto L16
            r4 = 15
            return r4
        L16:
            r1 = 24
            boolean r4 = r4.Q(r1, r0, r5)
            if (r4 != 0) goto L1f
            return r2
        L1f:
            r4 = 0
            return r4
    }

    public final java.lang.Object b0(java.lang.Object r6, java.lang.String r7) {
            r5 = this;
            java.lang.String r0 = "_ev"
            boolean r0 = r0.equals(r7)
            r1 = 256(0x100, float:3.59E-43)
            r2 = 1
            r3 = 500(0x1f4, float:7.0E-43)
            Re.R0 r4 = r5.f18141a
            if (r0 == 0) goto L1d
            Re.j r7 = r4.f17595g
            r7.getClass()
            int r7 = java.lang.Math.max(r3, r1)
            java.lang.Object r5 = r5.w(r7, r6, r2, r2)
            return r5
        L1d:
            boolean r7 = m0(r7)
            if (r7 == 0) goto L2d
            Re.j r7 = r4.f17595g
            r7.getClass()
            int r3 = java.lang.Math.max(r3, r1)
            goto L32
        L2d:
            Re.j r7 = r4.f17595g
            r7.getClass()
        L32:
            r7 = 0
            java.lang.Object r5 = r5.w(r3, r6, r7, r2)
            return r5
    }

    public final boolean f0(java.lang.String r7, java.lang.String r8) {
            r6 = this;
            r0 = 0
            if (r8 != 0) goto Lf
            Re.m0 r6 = r6.j()
            java.lang.String r8 = "Name is required and can't be null. Type"
            Re.o0 r6 = r6.f17993h
            r6.a(r7, r8)
            return r0
        Lf:
            int r1 = r8.length()
            if (r1 != 0) goto L21
            Re.m0 r6 = r6.j()
            java.lang.String r8 = "Name is required and can't be empty. Type"
            Re.o0 r6 = r6.f17993h
            r6.a(r7, r8)
            return r0
        L21:
            int r1 = r8.codePointAt(r0)
            boolean r2 = java.lang.Character.isLetter(r1)
            r3 = 95
            if (r2 != 0) goto L3b
            if (r1 == r3) goto L3b
            Re.m0 r6 = r6.j()
            java.lang.String r1 = "Name must start with a letter or _ (underscore). Type, name"
            Re.o0 r6 = r6.f17993h
            r6.c(r1, r7, r8)
            return r0
        L3b:
            int r2 = r8.length()
            int r1 = java.lang.Character.charCount(r1)
        L43:
            if (r1 >= r2) goto L63
            int r4 = r8.codePointAt(r1)
            if (r4 == r3) goto L5d
            boolean r5 = java.lang.Character.isLetterOrDigit(r4)
            if (r5 != 0) goto L5d
            Re.m0 r6 = r6.j()
            java.lang.String r1 = "Name must consist of letters, digits or _ (underscores). Type, name"
            Re.o0 r6 = r6.f17993h
            r6.c(r1, r7, r8)
            return r0
        L5d:
            int r4 = java.lang.Character.charCount(r4)
            int r1 = r1 + r4
            goto L43
        L63:
            r6 = 1
            return r6
    }

    public final java.lang.Object g0(java.lang.Object r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "_ldl"
            boolean r0 = r0.equals(r4)
            r1 = 0
            if (r0 == 0) goto L13
            int r4 = p0(r4)
            r0 = 1
            java.lang.Object r2 = r2.w(r4, r3, r0, r1)
            return r2
        L13:
            int r4 = p0(r4)
            java.lang.Object r2 = r2.w(r4, r3, r1, r1)
            return r2
    }

    public final boolean h0(android.content.Context r3, java.lang.String r4) {
            r2 = this;
            javax.security.auth.x500.X500Principal r0 = new javax.security.auth.x500.X500Principal
            java.lang.String r1 = "CN=Android Debug,O=Android,C=US"
            r0.<init>(r1)
            ue.b r3 = p423ue.c.a(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            r1 = 64
            android.content.pm.PackageInfo r3 = r3.b(r1, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            if (r3 == 0) goto L56
            android.content.pm.Signature[] r3 = r3.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            if (r3 == 0) goto L56
            int r4 = r3.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            if (r4 <= 0) goto L56
            r4 = 0
            r3 = r3[r4]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            java.lang.String r4 = "X.509"
            java.security.cert.CertificateFactory r4 = java.security.cert.CertificateFactory.getInstance(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            byte[] r3 = r3.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            r1.<init>(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            java.security.cert.Certificate r3 = r4.generateCertificate(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            javax.security.auth.x500.X500Principal r3 = r3.getSubjectX500Principal()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            boolean r2 = r3.equals(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L3b java.security.cert.CertificateException -> L3d
            return r2
        L3b:
            r3 = move-exception
            goto L3f
        L3d:
            r3 = move-exception
            goto L4b
        L3f:
            Re.m0 r2 = r2.j()
            java.lang.String r4 = "Package name not found"
            Re.o0 r2 = r2.f17991f
            r2.a(r3, r4)
            goto L56
        L4b:
            Re.m0 r2 = r2.j()
            java.lang.String r4 = "Error obtaining certificate"
            Re.o0 r2 = r2.f17991f
            r2.a(r3, r4)
        L56:
            r2 = 1
            return r2
    }

    public final boolean i0(java.lang.String r6, java.lang.String r7) {
            r5 = this;
            r0 = 0
            if (r7 != 0) goto Lf
            Re.m0 r5 = r5.j()
            java.lang.String r7 = "Name is required and can't be null. Type"
            Re.o0 r5 = r5.f17993h
            r5.a(r6, r7)
            return r0
        Lf:
            int r1 = r7.length()
            if (r1 != 0) goto L21
            Re.m0 r5 = r5.j()
            java.lang.String r7 = "Name is required and can't be empty. Type"
            Re.o0 r5 = r5.f17993h
            r5.a(r6, r7)
            return r0
        L21:
            int r1 = r7.codePointAt(r0)
            boolean r2 = java.lang.Character.isLetter(r1)
            if (r2 != 0) goto L37
            Re.m0 r5 = r5.j()
            java.lang.String r1 = "Name must start with a letter. Type, name"
            Re.o0 r5 = r5.f17993h
            r5.c(r1, r6, r7)
            return r0
        L37:
            int r2 = r7.length()
            int r1 = java.lang.Character.charCount(r1)
        L3f:
            if (r1 >= r2) goto L61
            int r3 = r7.codePointAt(r1)
            r4 = 95
            if (r3 == r4) goto L5b
            boolean r4 = java.lang.Character.isLetterOrDigit(r3)
            if (r4 != 0) goto L5b
            Re.m0 r5 = r5.j()
            java.lang.String r1 = "Name must consist of letters, digits or _ (underscores). Type, name"
            Re.o0 r5 = r5.f17993h
            r5.c(r1, r6, r7)
            return r0
        L5b:
            int r3 = java.lang.Character.charCount(r3)
            int r1 = r1 + r3
            goto L3f
        L61:
            r5 = 1
            return r5
    }

    public final boolean k0(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L8
            r0 = 1
            return r0
        L8:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L10
            r0 = 0
            return r0
        L10:
            Re.R0 r0 = r0.f18141a
            Re.j r0 = r0.f17595g
            java.lang.String r2 = "debug.firebase.analytics.app"
            java.lang.String r0 = r0.i(r2)
            boolean r0 = r0.equals(r1)
            return r0
    }

    @Override // Re.AbstractC2002x1
    public final boolean l() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final boolean l0(java.lang.String r2) {
            r1 = this;
            r1.g()
            Re.R0 r0 = r1.f18141a
            android.content.Context r0 = r0.f17583a
            ue.b r0 = p423ue.c.a(r0)
            android.content.Context r0 = r0.f76877a
            int r0 = r0.checkCallingOrSelfPermission(r2)
            if (r0 != 0) goto L15
            r1 = 1
            return r1
        L15:
            Re.m0 r1 = r1.j()
            java.lang.String r0 = "Permission not granted"
            Re.o0 r1 = r1.f17997y
            r1.a(r2, r0)
            r1 = 0
            return r1
    }

    public final int m(java.lang.Object r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "_ldl"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L13
            java.lang.String r0 = "user property referrer"
            int r1 = p0(r4)
            boolean r2 = r2.P(r1, r3, r0, r4)
            goto L1d
        L13:
            java.lang.String r0 = "user property"
            int r1 = p0(r4)
            boolean r2 = r2.P(r1, r3, r0, r4)
        L1d:
            if (r2 == 0) goto L21
            r2 = 0
            return r2
        L21:
            r2 = 7
            return r2
    }

    public final int n(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "event"
            boolean r1 = r4.f0(r0, r5)
            r2 = 2
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.String[] r1 = Re.D1.f17220b
            java.lang.String[] r3 = Re.D1.f17221c
            boolean r1 = r4.X(r0, r1, r3, r5)
            if (r1 != 0) goto L17
            r4 = 13
            return r4
        L17:
            r1 = 40
            boolean r4 = r4.Q(r1, r0, r5)
            if (r4 != 0) goto L20
            return r2
        L20:
            r4 = 0
            return r4
    }

    public final int n0() {
            r3 = this;
            java.lang.Integer r0 = r3.f18049h
            if (r0 != 0) goto L24
            je.f r0 = p206je.C5159f.f61155b
            Re.R0 r1 = r3.f18141a
            android.content.Context r1 = r1.f17583a
            r0.getClass()
            java.util.concurrent.atomic.AtomicBoolean r0 = p206je.i.f61157a
            r0 = 0
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1c
            java.lang.String r2 = "com.google.android.gms"
            android.content.pm.PackageInfo r0 = r1.getPackageInfo(r2, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1c
            int r0 = r0.versionCode
        L1c:
            int r0 = r0 / 1000
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.f18049h = r0
        L24:
            java.lang.Integer r3 = r3.f18049h
            int r3 = r3.intValue()
            return r3
    }

    public final int o(java.lang.String r12, java.lang.String r13, java.lang.Object r14, android.os.Bundle r15, java.util.List r16, boolean r17, boolean r18) {
            r11 = this;
            r11.g()
            boolean r1 = T(r14)
            java.lang.String r2 = "param"
            Re.R0 r3 = r11.f18141a
            r4 = 0
            if (r1 == 0) goto L8e
            if (r18 == 0) goto L8b
            java.lang.String[] r1 = Re.B1.f17187d
            boolean r1 = W(r13, r1)
            if (r1 != 0) goto L1b
            r11 = 20
            return r11
        L1b:
            Re.K2 r1 = J3.C1344j.d(r3)
            boolean r5 = r1.y()
            if (r5 != 0) goto L26
            goto L33
        L26:
            Re.o4 r1 = r1.e()
            int r1 = r1.n0()
            r5 = 200900(0x310c4, float:2.81521E-40)
            if (r1 < r5) goto L88
        L33:
            boolean r1 = r14 instanceof android.os.Parcelable[]
            if (r1 == 0) goto L3c
            r5 = r14
            android.os.Parcelable[] r5 = (android.os.Parcelable[]) r5
            int r5 = r5.length
            goto L47
        L3c:
            boolean r5 = r14 instanceof java.util.ArrayList
            if (r5 == 0) goto L8e
            r5 = r14
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r5 = r5.size()
        L47:
            r6 = 200(0xc8, float:2.8E-43)
            if (r5 <= r6) goto L8e
            Re.m0 r7 = r11.j()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            Re.o0 r7 = r7.l
            java.lang.String r8 = "Parameter array is too long; discarded. Value kind, name, array length"
            r7.d(r8, r2, r13, r5)
            if (r1 == 0) goto L6c
            r1 = r14
            android.os.Parcelable[] r1 = (android.os.Parcelable[]) r1
            int r5 = r1.length
            if (r5 <= r6) goto L85
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r6)
            android.os.Parcelable[] r1 = (android.os.Parcelable[]) r1
            r15.putParcelableArray(r13, r1)
            goto L85
        L6c:
            boolean r1 = r14 instanceof java.util.ArrayList
            if (r1 == 0) goto L85
            r1 = r14
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r5 = r1.size()
            if (r5 <= r6) goto L85
            java.util.ArrayList r5 = new java.util.ArrayList
            java.util.List r1 = r1.subList(r4, r6)
            r5.<init>(r1)
            r15.putParcelableArrayList(r13, r5)
        L85:
            r0 = 17
            goto L8f
        L88:
            r11 = 25
            return r11
        L8b:
            r11 = 21
            return r11
        L8e:
            r0 = r4
        L8f:
            boolean r1 = m0(r12)
            r5 = 500(0x1f4, float:7.0E-43)
            if (r1 != 0) goto La4
            boolean r1 = m0(r13)
            if (r1 == 0) goto L9e
            goto La4
        L9e:
            Re.j r1 = r3.f17595g
            r1.getClass()
            goto Laf
        La4:
            Re.j r1 = r3.f17595g
            r1.getClass()
            r1 = 256(0x100, float:3.59E-43)
            int r5 = java.lang.Math.max(r5, r1)
        Laf:
            boolean r1 = r11.P(r5, r14, r2, r13)
            if (r1 == 0) goto Lb7
            goto L135
        Lb7:
            if (r18 == 0) goto L136
            boolean r1 = r14 instanceof android.os.Bundle
            if (r1 == 0) goto Lcb
            r8 = r14
            android.os.Bundle r8 = (android.os.Bundle) r8
            r5 = r11
            r6 = r12
            r7 = r13
            r9 = r16
            r10 = r17
            r5.N(r6, r7, r8, r9, r10)
            return r0
        Lcb:
            boolean r1 = r14 instanceof android.os.Parcelable[]
            if (r1 == 0) goto Lfb
            android.os.Parcelable[] r14 = (android.os.Parcelable[]) r14
            int r7 = r14.length
            r8 = r4
        Ld3:
            if (r8 >= r7) goto L135
            r1 = r14[r8]
            boolean r2 = r1 instanceof android.os.Bundle
            if (r2 != 0) goto Leb
            Re.m0 r11 = r11.j()
            java.lang.Class r12 = r1.getClass()
            Re.o0 r11 = r11.l
            java.lang.String r14 = "All Parcelable[] elements must be of type Bundle. Value type, name"
            r11.c(r14, r12, r13)
            goto L136
        Leb:
            r4 = r1
            android.os.Bundle r4 = (android.os.Bundle) r4
            r1 = r11
            r2 = r12
            r3 = r13
            r5 = r16
            r6 = r17
            r1.N(r2, r3, r4, r5, r6)
            int r8 = r8 + 1
            goto Ld3
        Lfb:
            boolean r1 = r14 instanceof java.util.ArrayList
            if (r1 == 0) goto L136
            java.util.ArrayList r14 = (java.util.ArrayList) r14
            int r7 = r14.size()
        L105:
            if (r4 >= r7) goto L135
            java.lang.Object r1 = r14.get(r4)
            int r8 = r4 + 1
            boolean r2 = r1 instanceof android.os.Bundle
            if (r2 != 0) goto L126
            Re.m0 r11 = r11.j()
            if (r1 == 0) goto L11c
            java.lang.Class r12 = r1.getClass()
            goto L11e
        L11c:
            java.lang.String r12 = "null"
        L11e:
            Re.o0 r11 = r11.l
            java.lang.String r14 = "All ArrayList elements must be of type Bundle. Value type, name"
            r11.c(r14, r12, r13)
            goto L136
        L126:
            r4 = r1
            android.os.Bundle r4 = (android.os.Bundle) r4
            r1 = r11
            r2 = r12
            r3 = r13
            r5 = r16
            r6 = r17
            r1.N(r2, r3, r4, r5, r6)
            r4 = r8
            goto L105
        L135:
            return r0
        L136:
            r11 = 4
            return r11
    }

    public final long q0() {
            r11 = this;
            r11.g()
            Re.R0 r0 = r11.f18141a
            Re.b0 r0 = r0.o()
            java.lang.String r0 = r0.p()
            boolean r0 = j0(r0)
            r1 = 0
            if (r0 != 0) goto L16
            return r1
        L16:
            r0 = 30
            int r3 = android.os.ext.SdkExtensions.getExtensionVersion(r0)
            r4 = 0
            r5 = 4
            r6 = 0
            if (r3 >= r5) goto L24
            r7 = 8
            goto L46
        L24:
            int r0 = android.os.ext.SdkExtensions.getExtensionVersion(r0)
            r3 = 3
            if (r0 <= r3) goto L33
            r0 = 1000000(0xf4240, float:1.401298E-39)
            int r0 = android.os.ext.SdkExtensions.getExtensionVersion(r0)
            goto L34
        L33:
            r0 = r4
        L34:
            Re.S<java.lang.Integer> r3 = Re.I.f17376j0
            java.lang.Object r3 = r3.a(r6)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            if (r0 >= r3) goto L45
            r7 = 16
            goto L46
        L45:
            r7 = r1
        L46:
            java.lang.String r0 = "android.permission.ACCESS_ADSERVICES_ATTRIBUTION"
            boolean r0 = r11.l0(r0)
            if (r0 != 0) goto L51
            r9 = 2
            long r7 = r7 | r9
        L51:
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 != 0) goto Laa
            java.lang.Boolean r0 = r11.f18048g
            if (r0 != 0) goto L9f
            Z4.a r0 = r11.s0()
            if (r0 != 0) goto L60
            goto La5
        L60:
            Zf.q r0 = r0.a()
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L83
            r9 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r0 = r0.get(r9, r3)     // Catch: java.lang.Throwable -> L83
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L7c
            int r3 = r0.intValue()     // Catch: java.lang.Throwable -> L79
            r5 = 1
            if (r3 != r5) goto L7c
            r4 = r5
            goto L7c
        L79:
            r3 = move-exception
            r6 = r0
            goto L84
        L7c:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L79
            r11.f18048g = r3     // Catch: java.lang.Throwable -> L79
            goto L94
        L83:
            r3 = move-exception
        L84:
            Re.m0 r0 = r11.j()
            java.lang.String r4 = "Measurement manager api exception"
            Re.o0 r0 = r0.f17994j
            r0.a(r3, r4)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r11.f18048g = r0
            r0 = r6
        L94:
            Re.m0 r3 = r11.j()
            java.lang.String r4 = "Measurement manager api status result"
            Re.o0 r3 = r3.f17987H
            r3.a(r0, r4)
        L9f:
            java.lang.Boolean r11 = r11.f18048g
            boolean r4 = r11.booleanValue()
        La5:
            if (r4 != 0) goto Laa
            r3 = 64
            long r7 = r7 | r3
        Laa:
            int r11 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r11 != 0) goto Lb1
            r0 = 1
            return r0
        Lb1:
            return r7
    }

    public final Re.G r(java.lang.String r7, android.os.Bundle r8, java.lang.String r9, long r10, boolean r12) {
            r6 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L8
            r6 = 0
            return r6
        L8:
            int r0 = r6.n(r7)
            if (r0 != 0) goto L3e
            android.os.Bundle r0 = new android.os.Bundle
            if (r8 == 0) goto L16
            r0.<init>(r8)
            goto L19
        L16:
            r0.<init>()
        L19:
            java.lang.String r8 = "_o"
            r0.putString(r8, r9)
            java.util.List r8 = java.util.Collections.singletonList(r8)
            r1 = 1
            android.os.Bundle r8 = r6.u(r7, r0, r8, r1)
            if (r12 == 0) goto L2d
            android.os.Bundle r8 = r6.t(r8)
        L2d:
            p283ne.C5538m.h(r8)
            Re.G r0 = new Re.G
            Re.F r2 = new Re.F
            r2.<init>(r8)
            r1 = r7
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4)
            return r0
        L3e:
            r1 = r7
            Re.m0 r7 = r6.j()
            Re.R0 r6 = r6.f18141a
            Re.f0 r6 = r6.f17603y
            java.lang.String r6 = r6.g(r1)
            Re.o0 r7 = r7.f17991f
            java.lang.String r8 = "Invalid conditional property event name"
            r7.a(r6, r8)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>()
            throw r6
    }

    public final long r0() {
            r6 = this;
            java.util.concurrent.atomic.AtomicLong r0 = r6.f18045d
            long r0 = r0.get()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L35
            java.util.concurrent.atomic.AtomicLong r0 = r6.f18045d
            monitor-enter(r0)
            java.util.Random r1 = new java.util.Random     // Catch: java.lang.Throwable -> L32
            long r2 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L32
            Re.R0 r4 = r6.f18141a     // Catch: java.lang.Throwable -> L32
            se.a r4 = r4.f17572H     // Catch: java.lang.Throwable -> L32
            r4.getClass()     // Catch: java.lang.Throwable -> L32
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L32
            long r2 = r2 ^ r4
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L32
            long r1 = r1.nextLong()     // Catch: java.lang.Throwable -> L32
            int r3 = r6.f18046e     // Catch: java.lang.Throwable -> L32
            int r3 = r3 + 1
            r6.f18046e = r3     // Catch: java.lang.Throwable -> L32
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L32
            long r1 = r1 + r3
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return r1
        L32:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r6
        L35:
            java.util.concurrent.atomic.AtomicLong r0 = r6.f18045d
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicLong r1 = r6.f18045d     // Catch: java.lang.Throwable -> L49
            r2 = -1
            r4 = 1
            r1.compareAndSet(r2, r4)     // Catch: java.lang.Throwable -> L49
            java.util.concurrent.atomic.AtomicLong r6 = r6.f18045d     // Catch: java.lang.Throwable -> L49
            long r1 = r6.getAndIncrement()     // Catch: java.lang.Throwable -> L49
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L49
            return r1
        L49:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L49
            throw r6
    }

    public final android.os.Bundle s(android.net.Uri r18) {
            r17 = this;
            r0 = r18
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r2 = r0.isHierarchical()     // Catch: java.lang.UnsupportedOperationException -> L43
            java.lang.String r3 = "sfmc_id"
            java.lang.String r4 = "srsltid"
            java.lang.String r5 = "dclid"
            java.lang.String r6 = "gbraid"
            java.lang.String r7 = "gclid"
            if (r2 == 0) goto L46
            java.lang.String r2 = "utm_campaign"
            java.lang.String r2 = r0.getQueryParameter(r2)     // Catch: java.lang.UnsupportedOperationException -> L43
            java.lang.String r8 = "utm_source"
            java.lang.String r8 = r0.getQueryParameter(r8)     // Catch: java.lang.UnsupportedOperationException -> L43
            java.lang.String r9 = "utm_medium"
            java.lang.String r9 = r0.getQueryParameter(r9)     // Catch: java.lang.UnsupportedOperationException -> L43
            java.lang.String r10 = r0.getQueryParameter(r7)     // Catch: java.lang.UnsupportedOperationException -> L43
            java.lang.String r11 = r0.getQueryParameter(r6)     // Catch: java.lang.UnsupportedOperationException -> L43
            java.lang.String r12 = "utm_id"
            java.lang.String r12 = r0.getQueryParameter(r12)     // Catch: java.lang.UnsupportedOperationException -> L43
            java.lang.String r13 = r0.getQueryParameter(r5)     // Catch: java.lang.UnsupportedOperationException -> L43
            java.lang.String r14 = r0.getQueryParameter(r4)     // Catch: java.lang.UnsupportedOperationException -> L43
            java.lang.String r15 = r0.getQueryParameter(r3)     // Catch: java.lang.UnsupportedOperationException -> L43
            goto L4f
        L43:
            r0 = move-exception
            goto L17e
        L46:
            r2 = r1
            r8 = r2
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
        L4f:
            boolean r16 = android.text.TextUtils.isEmpty(r2)
            if (r16 == 0) goto L87
            boolean r16 = android.text.TextUtils.isEmpty(r8)
            if (r16 == 0) goto L87
            boolean r16 = android.text.TextUtils.isEmpty(r9)
            if (r16 == 0) goto L87
            boolean r16 = android.text.TextUtils.isEmpty(r10)
            if (r16 == 0) goto L87
            boolean r16 = android.text.TextUtils.isEmpty(r11)
            if (r16 == 0) goto L87
            boolean r16 = android.text.TextUtils.isEmpty(r12)
            if (r16 == 0) goto L87
            boolean r16 = android.text.TextUtils.isEmpty(r13)
            if (r16 == 0) goto L87
            boolean r16 = android.text.TextUtils.isEmpty(r14)
            if (r16 == 0) goto L87
            boolean r16 = android.text.TextUtils.isEmpty(r15)
            if (r16 != 0) goto L86
            goto L87
        L86:
            return r1
        L87:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            boolean r16 = android.text.TextUtils.isEmpty(r2)
            if (r16 != 0) goto L9a
            r16 = r3
            java.lang.String r3 = "campaign"
            r1.putString(r3, r2)
            goto L9c
        L9a:
            r16 = r3
        L9c:
            boolean r2 = android.text.TextUtils.isEmpty(r8)
            if (r2 != 0) goto La7
            java.lang.String r2 = "source"
            r1.putString(r2, r8)
        La7:
            boolean r2 = android.text.TextUtils.isEmpty(r9)
            if (r2 != 0) goto Lb2
            java.lang.String r2 = "medium"
            r1.putString(r2, r9)
        Lb2:
            boolean r2 = android.text.TextUtils.isEmpty(r10)
            if (r2 != 0) goto Lbb
            r1.putString(r7, r10)
        Lbb:
            boolean r2 = android.text.TextUtils.isEmpty(r11)
            if (r2 != 0) goto Lc4
            r1.putString(r6, r11)
        Lc4:
            java.lang.String r2 = "gad_source"
            java.lang.String r3 = r0.getQueryParameter(r2)
            boolean r6 = android.text.TextUtils.isEmpty(r3)
            if (r6 != 0) goto Ld3
            r1.putString(r2, r3)
        Ld3:
            java.lang.String r2 = "utm_term"
            java.lang.String r2 = r0.getQueryParameter(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto Le4
            java.lang.String r3 = "term"
            r1.putString(r3, r2)
        Le4:
            java.lang.String r2 = "utm_content"
            java.lang.String r2 = r0.getQueryParameter(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto Lf5
            java.lang.String r3 = "content"
            r1.putString(r3, r2)
        Lf5:
            java.lang.String r2 = "aclid"
            java.lang.String r3 = r0.getQueryParameter(r2)
            boolean r6 = android.text.TextUtils.isEmpty(r3)
            if (r6 != 0) goto L104
            r1.putString(r2, r3)
        L104:
            java.lang.String r2 = "cp1"
            java.lang.String r3 = r0.getQueryParameter(r2)
            boolean r6 = android.text.TextUtils.isEmpty(r3)
            if (r6 != 0) goto L113
            r1.putString(r2, r3)
        L113:
            java.lang.String r2 = "anid"
            java.lang.String r3 = r0.getQueryParameter(r2)
            boolean r6 = android.text.TextUtils.isEmpty(r3)
            if (r6 != 0) goto L122
            r1.putString(r2, r3)
        L122:
            boolean r2 = android.text.TextUtils.isEmpty(r12)
            if (r2 != 0) goto L12d
            java.lang.String r2 = "campaign_id"
            r1.putString(r2, r12)
        L12d:
            boolean r2 = android.text.TextUtils.isEmpty(r13)
            if (r2 != 0) goto L136
            r1.putString(r5, r13)
        L136:
            java.lang.String r2 = "utm_source_platform"
            java.lang.String r2 = r0.getQueryParameter(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L147
            java.lang.String r3 = "source_platform"
            r1.putString(r3, r2)
        L147:
            java.lang.String r2 = "utm_creative_format"
            java.lang.String r2 = r0.getQueryParameter(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L158
            java.lang.String r3 = "creative_format"
            r1.putString(r3, r2)
        L158:
            java.lang.String r2 = "utm_marketing_tactic"
            java.lang.String r0 = r0.getQueryParameter(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L169
            java.lang.String r2 = "marketing_tactic"
            r1.putString(r2, r0)
        L169:
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            if (r0 != 0) goto L172
            r1.putString(r4, r14)
        L172:
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            if (r0 != 0) goto L17d
            r0 = r16
            r1.putString(r0, r15)
        L17d:
            return r1
        L17e:
            Re.m0 r2 = r17.j()
            java.lang.String r3 = "Install referrer url isn't a hierarchical URI"
            Re.o0 r2 = r2.f17994j
            r2.a(r0, r3)
            return r1
    }

    public final Z4.a s0() {
            r7 = this;
            Z4.a$a r0 = r7.f18047f
            if (r0 != 0) goto L70
            Re.R0 r0 = r7.f18141a
            android.content.Context r0 = r0.f17583a
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r0, r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            X4.b r2 = X4.b.f25786a
            r3 = 33
            if (r1 < r3) goto L18
            r2.a()
        L18:
            r4 = 0
            if (r1 < r3) goto L20
            int r2 = r2.a()
            goto L21
        L20:
            r2 = r4
        L21:
            r3 = 5
            r5 = 0
            if (r2 < r3) goto L3c
            a5.e r1 = new a5.e
            java.lang.Class r2 = A1.C0939c.e()
            java.lang.Object r0 = r0.getSystemService(r2)
            java.lang.String r2 = "context.getSystemService…ementManager::class.java)"
            kotlin.jvm.internal.l.f(r0, r2)
            android.adservices.measurement.MeasurementManager r0 = A1.C0940d.b(r0)
            r1.<init>(r0)
            goto L67
        L3c:
            X4.a r2 = X4.a.f25785a
            r3 = 32
            r6 = 31
            if (r1 == r6) goto L46
            if (r1 != r3) goto L4a
        L46:
            int r4 = r2.a()
        L4a:
            r1 = 9
            if (r4 < r1) goto L66
            a5.b r1 = new a5.b
            r1.<init>(r0)
            java.lang.Object r0 = r1.invoke(r0)     // Catch: java.lang.NoClassDefFoundError -> L58
            goto L62
        L58:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 == r6) goto L5e
            if (r0 != r3) goto L61
        L5e:
            r2.a()
        L61:
            r0 = r5
        L62:
            r1 = r0
            a5.c r1 = (p007a5.c) r1
            goto L67
        L66:
            r1 = r5
        L67:
            if (r1 == 0) goto L6e
            Z4.a$a r5 = new Z4.a$a
            r5.<init>(r1)
        L6e:
            r7.f18047f = r5
        L70:
            Z4.a$a r7 = r7.f18047f
            return r7
    }

    public final android.os.Bundle t(android.os.Bundle r6) {
            r5 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            if (r6 == 0) goto L3d
            java.util.Set r1 = r6.keySet()
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3d
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r6.get(r2)
            java.lang.Object r3 = r5.b0(r3, r2)
            if (r3 != 0) goto L39
            Re.m0 r3 = r5.j()
            Re.R0 r4 = r5.f18141a
            Re.f0 r4 = r4.f17603y
            java.lang.String r2 = r4.f(r2)
            Re.o0 r3 = r3.l
            java.lang.String r4 = "Param value can't be null"
            r3.a(r2, r4)
            goto Lf
        L39:
            r5.E(r0, r2, r3)
            goto Lf
        L3d:
            return r0
    }

    public final java.lang.String t0() {
            r3 = this;
            r0 = 16
            byte[] r0 = new byte[r0]
            java.security.SecureRandom r3 = r3.v0()
            r3.nextBytes(r0)
            java.util.Locale r3 = java.util.Locale.US
            java.math.BigInteger r1 = new java.math.BigInteger
            r2 = 1
            r1.<init>(r2, r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r1}
            java.lang.String r1 = "%032x"
            java.lang.String r3 = java.lang.String.format(r3, r1, r0)
            return r3
    }

    public final android.os.Bundle u(java.lang.String r18, android.os.Bundle r19, java.util.List r20, boolean r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            r8 = r19
            r5 = r20
            java.lang.String[] r2 = Re.D1.f17223e
            boolean r7 = W(r1, r2)
            r9 = 0
            if (r8 == 0) goto L105
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>(r8)
            Re.R0 r10 = r0.f18141a
            Re.j r2 = r10.f17595g
            Re.o4 r2 = r2.e()
            r3 = 201500000(0xc02a560, float:1.0064601E-31)
            boolean r2 = r2.Z(r3)
            if (r2 == 0) goto L2b
            r2 = 100
        L29:
            r11 = r2
            goto L2e
        L2b:
            r2 = 25
            goto L29
        L2e:
            java.util.TreeSet r2 = new java.util.TreeSet
            java.util.Set r3 = r8.keySet()
            r2.<init>(r3)
            java.util.Iterator r12 = r2.iterator()
            r14 = 0
        L3c:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L104
            java.lang.Object r2 = r12.next()
            java.lang.String r2 = (java.lang.String) r2
            r3 = 3
            if (r5 == 0) goto L54
            boolean r6 = r5.contains(r2)
            if (r6 != 0) goto L52
            goto L54
        L52:
            r13 = 0
            goto L94
        L54:
            r6 = 40
            r15 = 14
            java.lang.String r13 = "event param"
            if (r21 != 0) goto L75
            boolean r16 = r0.i0(r13, r2)
            if (r16 != 0) goto L65
        L62:
            r16 = r3
            goto L77
        L65:
            boolean r16 = r0.X(r13, r9, r9, r2)
            if (r16 != 0) goto L6e
            r16 = r15
            goto L77
        L6e:
            boolean r16 = r0.Q(r6, r13, r2)
            if (r16 != 0) goto L75
            goto L62
        L75:
            r16 = 0
        L77:
            if (r16 != 0) goto L92
            boolean r16 = r0.f0(r13, r2)
            if (r16 != 0) goto L81
        L7f:
            r15 = r3
            goto L90
        L81:
            boolean r16 = r0.X(r13, r9, r9, r2)
            if (r16 != 0) goto L88
            goto L90
        L88:
            boolean r6 = r0.Q(r6, r13, r2)
            if (r6 != 0) goto L8f
            goto L7f
        L8f:
            r15 = 0
        L90:
            r13 = r15
            goto L94
        L92:
            r13 = r16
        L94:
            if (r13 == 0) goto La2
            if (r13 != r3) goto L9a
            r3 = r2
            goto L9b
        L9a:
            r3 = r9
        L9b:
            B(r4, r13, r2, r3)
            r4.remove(r2)
            goto Ld1
        La2:
            java.lang.Object r3 = r8.get(r2)
            r6 = r21
            int r3 = r0.o(r1, r2, r3, r4, r5, r6, r7)
            r0 = 17
            if (r3 != r0) goto Lb6
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            B(r4, r3, r2, r0)
            goto Ld7
        Lb6:
            if (r3 == 0) goto Ld7
            java.lang.String r0 = "_ev"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto Ld7
            r0 = 21
            if (r3 != r0) goto Lc6
            r0 = r1
            goto Lc7
        Lc6:
            r0 = r2
        Lc7:
            java.lang.Object r5 = r8.get(r2)
            B(r4, r3, r0, r5)
            r4.remove(r2)
        Ld1:
            r0 = r17
            r5 = r20
            goto L3c
        Ld7:
            boolean r0 = o0(r2)
            if (r0 == 0) goto Ld1
            int r14 = r14 + 1
            if (r14 <= r11) goto Ld1
            java.lang.String r0 = "Event can't contain more than "
            java.lang.String r3 = " params"
            java.lang.String r0 = J3.C1358q.d(r11, r0, r3)
            Re.m0 r3 = r17.j()
            Re.f0 r5 = r10.f17603y
            java.lang.String r6 = r5.c(r1)
            java.lang.String r5 = r5.b(r8)
            Re.o0 r3 = r3.f17993h
            r3.c(r0, r6, r5)
            r0 = 5
            d0(r0, r4)
            r4.remove(r2)
            goto Ld1
        L104:
            return r4
        L105:
            return r9
    }

    public final java.security.SecureRandom v0() {
            r1 = this;
            r1.g()
            java.security.SecureRandom r0 = r1.f18044c
            if (r0 != 0) goto Le
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            r1.f18044c = r0
        Le:
            java.security.SecureRandom r1 = r1.f18044c
            return r1
    }

    public final java.lang.Object w(int r3, java.lang.Object r4, boolean r5, boolean r6) {
            r2 = this;
            if (r4 != 0) goto L4
            goto La7
        L4:
            boolean r0 = r4 instanceof java.lang.Long
            if (r0 != 0) goto Lb2
            boolean r0 = r4 instanceof java.lang.Double
            if (r0 == 0) goto Ld
            return r4
        Ld:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 == 0) goto L1d
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r2 = r4.intValue()
            long r2 = (long) r2
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            return r2
        L1d:
            boolean r0 = r4 instanceof java.lang.Byte
            if (r0 == 0) goto L2d
            java.lang.Byte r4 = (java.lang.Byte) r4
            byte r2 = r4.byteValue()
            long r2 = (long) r2
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            return r2
        L2d:
            boolean r0 = r4 instanceof java.lang.Short
            if (r0 == 0) goto L3d
            java.lang.Short r4 = (java.lang.Short) r4
            short r2 = r4.shortValue()
            long r2 = (long) r2
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            return r2
        L3d:
            boolean r0 = r4 instanceof java.lang.Boolean
            if (r0 == 0) goto L53
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r2 = r4.booleanValue()
            if (r2 == 0) goto L4c
            r2 = 1
            goto L4e
        L4c:
            r2 = 0
        L4e:
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            return r2
        L53:
            boolean r0 = r4 instanceof java.lang.Float
            if (r0 == 0) goto L62
            java.lang.Float r4 = (java.lang.Float) r4
            double r2 = r4.doubleValue()
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            return r2
        L62:
            boolean r0 = r4 instanceof java.lang.String
            if (r0 != 0) goto La9
            boolean r0 = r4 instanceof java.lang.Character
            if (r0 != 0) goto La9
            boolean r0 = r4 instanceof java.lang.CharSequence
            if (r0 == 0) goto L6f
            goto La9
        L6f:
            if (r6 == 0) goto La7
            boolean r3 = r4 instanceof android.os.Bundle[]
            if (r3 != 0) goto L79
            boolean r3 = r4 instanceof android.os.Parcelable[]
            if (r3 == 0) goto La7
        L79:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            android.os.Parcelable[] r4 = (android.os.Parcelable[]) r4
            int r5 = r4.length
            r6 = 0
        L82:
            if (r6 >= r5) goto L9c
            r0 = r4[r6]
            boolean r1 = r0 instanceof android.os.Bundle
            if (r1 == 0) goto L99
            android.os.Bundle r0 = (android.os.Bundle) r0
            android.os.Bundle r0 = r2.t(r0)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L99
            r3.add(r0)
        L99:
            int r6 = r6 + 1
            goto L82
        L9c:
            int r2 = r3.size()
            android.os.Bundle[] r2 = new android.os.Bundle[r2]
            java.lang.Object[] r2 = r3.toArray(r2)
            return r2
        La7:
            r2 = 0
            return r2
        La9:
            java.lang.String r2 = java.lang.String.valueOf(r4)
            java.lang.String r2 = x(r3, r2, r5)
            return r2
        Lb2:
            return r4
    }

    public final void y(Re.C1967q0 r9, int r10) {
            r8 = this;
            java.util.TreeSet r0 = new java.util.TreeSet
            android.os.Bundle r1 = r9.f18067d
            java.util.Set r1 = r1.keySet()
            r0.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L10:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L51
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = o0(r2)
            if (r3 == 0) goto L10
            int r1 = r1 + 1
            if (r1 <= r10) goto L10
            java.lang.String r3 = "Event can't contain more than "
            java.lang.String r4 = " params"
            java.lang.String r3 = J3.C1358q.d(r10, r3, r4)
            Re.m0 r4 = r8.j()
            Re.R0 r5 = r8.f18141a
            Re.f0 r6 = r5.f17603y
            java.lang.String r7 = r9.f18064a
            java.lang.String r6 = r6.c(r7)
            android.os.Bundle r7 = r9.f18067d
            Re.f0 r5 = r5.f17603y
            java.lang.String r5 = r5.b(r7)
            Re.o0 r4 = r4.f17993h
            r4.c(r3, r6, r5)
            r3 = 5
            d0(r3, r7)
            r7.remove(r2)
            goto L10
        L51:
            return
    }
}
