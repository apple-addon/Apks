package androidx.work.impl.foreground;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends androidx.lifecycle.F {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T5.b f34080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.app.NotificationManager f34081d;

    static {
            java.lang.String r0 = "SystemFgService"
            M5.r.b(r0)
            return
    }

    public SystemForegroundService() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void a() {
            r2 = this;
            android.content.Context r0 = r2.getApplicationContext()
            java.lang.String r1 = "notification"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            r2.f34081d = r0
            T5.b r0 = new T5.b
            android.content.Context r1 = r2.getApplicationContext()
            r0.<init>(r1)
            r2.f34080c = r0
            androidx.work.impl.foreground.SystemForegroundService r1 = r0.f21148j
            if (r1 == 0) goto L25
            M5.r r2 = M5.r.a()
            r2.getClass()
            return
        L25:
            r0.f21148j = r2
            return
    }

    public final void b(int r3, int r4, android.app.Notification r5) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L1a
            r2.startForeground(r3, r5, r4)     // Catch: java.lang.SecurityException -> La android.app.ForegroundServiceStartNotAllowedException -> L12
            return
        La:
            M5.r r2 = M5.r.a()
            r2.getClass()
            goto L19
        L12:
            M5.r r2 = M5.r.a()
            r2.getClass()
        L19:
            return
        L1a:
            r2.startForeground(r3, r5, r4)
            return
    }

    @Override // androidx.lifecycle.F, android.app.Service
    public final void onCreate() {
            r0 = this;
            super.onCreate()
            r0.a()
            return
    }

    @Override // androidx.lifecycle.F, android.app.Service
    public final void onDestroy() {
            r0 = this;
            super.onDestroy()
            T5.b r0 = r0.f34080c
            r0.e()
            return
    }

    @Override // android.app.Service
    public final int onStartCommand(android.content.Intent r3, int r4, int r5) {
            r2 = this;
            super.onStartCommand(r3, r4, r5)
            boolean r4 = r2.f34079b
            if (r4 == 0) goto L19
            M5.r r4 = M5.r.a()
            r4.getClass()
            T5.b r4 = r2.f34080c
            r4.e()
            r2.a()
            r4 = 0
            r2.f34079b = r4
        L19:
            if (r3 == 0) goto Lc2
            T5.b r2 = r2.f34080c
            r2.getClass()
            java.lang.String r4 = r3.getAction()
            java.lang.String r0 = "ACTION_START_FOREGROUND"
            boolean r0 = r0.equals(r4)
            java.lang.String r1 = "KEY_WORKSPEC_ID"
            if (r0 == 0) goto L4c
            M5.r r4 = M5.r.a()
            java.util.Objects.toString(r3)
            r4.getClass()
            java.lang.String r4 = r3.getStringExtra(r1)
            Re.N1 r5 = new Re.N1
            r0 = 2
            r5.<init>(r2, r0, r4)
            V5.b r4 = r2.f21141b
            r4.c(r5)
            r2.b(r3)
            goto Lc2
        L4c:
            java.lang.String r0 = "ACTION_NOTIFY"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L58
            r2.b(r3)
            goto Lc2
        L58:
            java.lang.String r0 = "ACTION_CANCEL_WORK"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L9f
            M5.r r4 = M5.r.a()
            java.util.Objects.toString(r3)
            r4.getClass()
            java.lang.String r3 = r3.getStringExtra(r1)
            if (r3 == 0) goto Lc2
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto Lc2
            java.util.UUID r3 = java.util.UUID.fromString(r3)
            N5.Z r2 = r2.f21140a
            r2.getClass()
            java.lang.String r4 = "id"
            kotlin.jvm.internal.l.g(r3, r4)
            androidx.work.a r4 = r2.f13010b
            M5.c r4 = r4.f34061m
            V5.b r5 = r2.f13012d
            androidx.work.impl.utils.m r5 = r5.b()
            java.lang.String r0 = "getSerialTaskExecutor(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            Ck.z0 r0 = new Ck.z0
            r1 = 1
            r0.<init>(r2, r1, r3)
            java.lang.String r2 = "CancelWorkById"
            M5.z.a(r4, r2, r5, r0)
            goto Lc2
        L9f:
            java.lang.String r3 = "ACTION_STOP_FOREGROUND"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto Lc2
            M5.r r3 = M5.r.a()
            r3.getClass()
            androidx.work.impl.foreground.SystemForegroundService r2 = r2.f21148j
            if (r2 == 0) goto Lc2
            r3 = 1
            r2.f34079b = r3
            M5.r r4 = M5.r.a()
            r4.getClass()
            r2.stopForeground(r3)
            r2.stopSelf(r5)
        Lc2:
            r2 = 3
            return r2
    }

    @Override // android.app.Service
    public final void onTimeout(int r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 35
            if (r0 < r1) goto L7
            return
        L7:
            T5.b r2 = r2.f34080c
            r0 = 2048(0x800, float:2.87E-42)
            r2.f(r3, r0)
            return
    }

    public final void onTimeout(int r1, int r2) {
            r0 = this;
            T5.b r0 = r0.f34080c
            r0.f(r1, r2)
            return
    }
}
