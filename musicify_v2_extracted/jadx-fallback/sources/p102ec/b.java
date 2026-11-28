package p102ec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum b extends java.lang.Enum<p102ec.b> {
    private static final /* synthetic */ p102ec.b[] $VALUES = null;
    public static final p102ec.b INSTANCE = null;
    private static final java.lang.String TAG = null;
    private Xh.d<java.util.List<android.telephony.CellInfo>> cellInfoSubject;
    private android.os.Handler handler;
    private android.telephony.PhoneStateListener phoneStateListener;
    private Xh.d<com.apple.android.music.metrics.f.d> radioAccessTechSubject;
    private Xh.d<android.telephony.SignalStrength> signalStrengthSubject;
    private android.os.HandlerThread thread;

    static {
            ec.b r0 = new ec.b
            java.lang.String r1 = "INSTANCE"
            r2 = 0
            r0.<init>(r1, r2)
            p102ec.b.INSTANCE = r0
            ec.b[] r0 = new p102ec.b[]{r0}
            p102ec.b.$VALUES = r0
            java.lang.Class<ec.b> r0 = p102ec.b.class
            java.lang.String r0 = r0.getSimpleName()
            p102ec.b.TAG = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static void a(p102ec.b r5) {
            monitor-enter(r5)
            java.lang.String r0 = p102ec.b.TAG     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = "Start Listening Internal"
            R6.b.m(r0, r1)     // Catch: java.lang.Throwable -> L30
            Xh.c r0 = Xh.c.p()     // Catch: java.lang.Throwable -> L30
            r5.radioAccessTechSubject = r0     // Catch: java.lang.Throwable -> L30
            Xh.c r0 = Xh.c.p()     // Catch: java.lang.Throwable -> L30
            r5.signalStrengthSubject = r0     // Catch: java.lang.Throwable -> L30
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Throwable -> L30
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = "android.permission.ACCESS_FINE_LOCATION"
            int r0 = p235l2.a.a(r0, r1)     // Catch: java.lang.Throwable -> L30
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L26
            r0 = r2
            goto L27
        L26:
            r0 = r1
        L27:
            if (r0 == 0) goto L32
            Xh.c r0 = Xh.c.p()     // Catch: java.lang.Throwable -> L30
            r5.cellInfoSubject = r0     // Catch: java.lang.Throwable -> L30
            goto L32
        L30:
            r0 = move-exception
            goto L62
        L32:
            ec.a r0 = new ec.a     // Catch: java.lang.Throwable -> L30
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L30
            r5.phoneStateListener = r0     // Catch: java.lang.Throwable -> L30
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = "phone"
            java.lang.Object r0 = r0.getSystemService(r3)     // Catch: java.lang.Throwable -> L30
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L60
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> L30
            java.lang.String r4 = "android.permission.ACCESS_FINE_LOCATION"
            int r3 = p235l2.a.a(r3, r4)     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L54
            r1 = r2
        L54:
            if (r1 == 0) goto L59
            r1 = 1344(0x540, float:1.883E-42)
            goto L5b
        L59:
            r1 = 320(0x140, float:4.48E-43)
        L5b:
            android.telephony.PhoneStateListener r2 = r5.phoneStateListener     // Catch: java.lang.Throwable -> L30
            r0.listen(r2, r1)     // Catch: java.lang.Throwable -> L30
        L60:
            monitor-exit(r5)
            return
        L62:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L30
            throw r0
    }

    public static /* bridge */ /* synthetic */ Xh.d e(p102ec.b r0) {
            Xh.d<java.util.List<android.telephony.CellInfo>> r0 = r0.cellInfoSubject
            return r0
    }

    public static /* bridge */ /* synthetic */ Xh.d g(p102ec.b r0) {
            Xh.d<com.apple.android.music.metrics.f$d> r0 = r0.radioAccessTechSubject
            return r0
    }

    public static /* bridge */ /* synthetic */ Xh.d n(p102ec.b r0) {
            Xh.d<android.telephony.SignalStrength> r0 = r0.signalStrengthSubject
            return r0
    }

    public static p102ec.b valueOf(java.lang.String r1) {
            java.lang.Class<ec.b> r0 = p102ec.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ec.b r1 = (p102ec.b) r1
            return r1
    }

    public static p102ec.b[] values() {
            ec.b[] r0 = p102ec.b.$VALUES
            java.lang.Object r0 = r0.clone()
            ec.b[] r0 = (p102ec.b[]) r0
            return r0
    }

    public final synchronized p522zh.i<java.util.List<android.telephony.CellInfo>> o() {
            r2 = this;
            monitor-enter(r2)
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Throwable -> L1a
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = "android.permission.ACCESS_FINE_LOCATION"
            int r0 = p235l2.a.a(r0, r1)     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L1c
            Xh.d<java.util.List<android.telephony.CellInfo>> r0 = r2.cellInfoSubject     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L1c
            monitor-exit(r2)
            return r0
        L1a:
            r0 = move-exception
            goto L27
        L1c:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1a
            r0.<init>()     // Catch: java.lang.Throwable -> L1a
            Kh.n r0 = p522zh.i.h(r0)     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r2)
            return r0
        L27:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            throw r0
    }

    public final synchronized boolean p() {
            r1 = this;
            monitor-enter(r1)
            android.telephony.PhoneStateListener r0 = r1.phoneStateListener     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            monitor-exit(r1)
            return r0
        La:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
    }

    public final synchronized p522zh.i<com.apple.android.music.metrics.f.d> q() {
            r2 = this;
            monitor-enter(r2)
            Xh.d<com.apple.android.music.metrics.f$d> r0 = r2.radioAccessTechSubject     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L7
            monitor-exit(r2)
            return r0
        L7:
            java.lang.String r0 = p102ec.b.TAG     // Catch: java.lang.Throwable -> L16
            java.lang.String r1 = "Tried to access RadioAccessTechObservable but it was null"
            R6.b.m(r0, r1)     // Catch: java.lang.Throwable -> L16
            com.apple.android.music.metrics.f$d r0 = com.apple.android.music.metrics.f.d.UNKNOWN     // Catch: java.lang.Throwable -> L16
            Kh.n r0 = p522zh.i.h(r0)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r2)
            return r0
        L16:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            throw r0
    }

    public final synchronized p522zh.i<android.telephony.SignalStrength> r() {
            r2 = this;
            monitor-enter(r2)
            Xh.d<android.telephony.SignalStrength> r0 = r2.signalStrengthSubject     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L7
            monitor-exit(r2)
            return r0
        L7:
            java.lang.String r0 = p102ec.b.TAG     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = "Tried to access SignalStrengthSubject but it was null"
            R6.b.m(r0, r1)     // Catch: java.lang.Throwable -> L12
            Kh.i r0 = Kh.i.f11080a     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)
            return r0
        L12:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r0
    }

    public final synchronized void s() {
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = p102ec.b.TAG     // Catch: java.lang.Throwable -> L35
            java.lang.String r1 = "Start Listening"
            R6.b.m(r0, r1)     // Catch: java.lang.Throwable -> L35
            android.telephony.PhoneStateListener r0 = r3.phoneStateListener     // Catch: java.lang.Throwable -> L35
            if (r0 != 0) goto L37
            android.os.Handler r0 = r3.handler     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L11
            goto L37
        L11:
            android.os.HandlerThread r0 = new android.os.HandlerThread     // Catch: java.lang.Throwable -> L35
            java.lang.String r1 = "CellularInfoListener"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L35
            r3.thread = r0     // Catch: java.lang.Throwable -> L35
            r0.start()     // Catch: java.lang.Throwable -> L35
            android.os.HandlerThread r0 = r3.thread     // Catch: java.lang.Throwable -> L35
            android.os.Looper r0 = r0.getLooper()     // Catch: java.lang.Throwable -> L35
            android.os.Handler r1 = new android.os.Handler     // Catch: java.lang.Throwable -> L35
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L35
            r3.handler = r1     // Catch: java.lang.Throwable -> L35
            com.apple.android.music.common.activity.j r0 = new com.apple.android.music.common.activity.j     // Catch: java.lang.Throwable -> L35
            r2 = 1
            r0.<init>(r3, r2)     // Catch: java.lang.Throwable -> L35
            r1.post(r0)     // Catch: java.lang.Throwable -> L35
            monitor-exit(r3)
            return
        L35:
            r0 = move-exception
            goto L39
        L37:
            monitor-exit(r3)
            return
        L39:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            throw r0
    }

    public final synchronized void t() {
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = p102ec.b.TAG     // Catch: java.lang.Throwable -> L15
            java.lang.String r1 = "Stop Listening"
            R6.b.m(r0, r1)     // Catch: java.lang.Throwable -> L15
            android.os.Handler r0 = r4.handler     // Catch: java.lang.Throwable -> L15
            r1 = 0
            if (r0 == 0) goto L17
            android.os.HandlerThread r0 = r4.thread     // Catch: java.lang.Throwable -> L15
            r0.quit()     // Catch: java.lang.Throwable -> L15
            r4.handler = r1     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r0 = move-exception
            goto L4a
        L17:
            android.telephony.PhoneStateListener r0 = r4.phoneStateListener     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L33
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Throwable -> L15
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> L15
            java.lang.String r2 = "phone"
            java.lang.Object r0 = r0.getSystemService(r2)     // Catch: java.lang.Throwable -> L15
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L33
            android.telephony.PhoneStateListener r2 = r4.phoneStateListener     // Catch: java.lang.Throwable -> L15
            r3 = 0
            r0.listen(r2, r3)     // Catch: java.lang.Throwable -> L15
            r4.phoneStateListener = r1     // Catch: java.lang.Throwable -> L15
        L33:
            Xh.d<com.apple.android.music.metrics.f$d> r0 = r4.radioAccessTechSubject     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L3a
            r0.b()     // Catch: java.lang.Throwable -> L15
        L3a:
            Xh.d<android.telephony.SignalStrength> r0 = r4.signalStrengthSubject     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L41
            r0.b()     // Catch: java.lang.Throwable -> L15
        L41:
            Xh.d<java.util.List<android.telephony.CellInfo>> r0 = r4.cellInfoSubject     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L48
            r0.b()     // Catch: java.lang.Throwable -> L15
        L48:
            monitor-exit(r4)
            return
        L4a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L15
            throw r0
    }
}
