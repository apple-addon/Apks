package p195j3;

/* JADX INFO: renamed from: j3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5084d extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.List<java.lang.String> f60048b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final android.content.IntentFilter f60049c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.profiles.E f60050a;

    static {
            java.lang.String r0 = "android.os.action.LOW_POWER_STANDBY_ENABLED_CHANGED"
            java.lang.String r1 = "android.os.action.DEVICE_IDLE_MODE_CHANGED"
            java.lang.String r2 = "android.os.action.LIGHT_DEVICE_IDLE_MODE_CHANGED"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r0}
            java.util.List r0 = p042bi.o.t(r0)
            p195j3.C5084d.f60048b = r0
            android.content.IntentFilter r1 = new android.content.IntentFilter
            r1.<init>()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            r1.addAction(r2)
            goto L1b
        L2b:
            p195j3.C5084d.f60049c = r1
            return
    }

    public C5084d(com.apple.android.music.profiles.E r1) {
            r0 = this;
            r0.<init>()
            r0.f60050a = r1
            return
    }

    public final void a(android.content.Context r4) {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.String r1 = "power"
            java.lang.Object r4 = r4.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.os.PowerManager"
            kotlin.jvm.internal.l.e(r4, r1)
            android.os.PowerManager r4 = (android.os.PowerManager) r4
            boolean r1 = r4.isDeviceIdleMode()
            r2 = 33
            if (r0 < r2) goto L25
            if (r1 != 0) goto L23
            boolean r4 = p195j3.C5081a.a(r4)
            if (r4 == 0) goto L20
            goto L23
        L20:
            r4 = 0
        L21:
            r1 = r4
            goto L25
        L23:
            r4 = 1
            goto L21
        L25:
            if (r1 == 0) goto L2c
            com.apple.android.music.profiles.E r3 = r3.f60050a
            r3.invoke()
        L2c:
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r2, android.content.Intent r3) {
            r1 = this;
            java.util.List<java.lang.String> r0 = p195j3.C5084d.f60048b
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r3 = r3.getAction()
            boolean r3 = p042bi.v.T(r0, r3)
            if (r3 == 0) goto L11
            r1.a(r2)
        L11:
            return
    }
}
