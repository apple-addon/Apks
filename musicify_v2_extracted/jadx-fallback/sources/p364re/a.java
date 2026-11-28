package p364re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f74946b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile p364re.a f74947c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f74948a;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p364re.a.f74946b = r0
            return
    }

    public a() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f74948a = r0
            return
    }

    public static p364re.a b() {
            re.a r0 = p364re.a.f74947c
            if (r0 != 0) goto L19
            java.lang.Object r0 = p364re.a.f74946b
            monitor-enter(r0)
            re.a r1 = p364re.a.f74947c     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L15
            re.a r1 = new re.a     // Catch: java.lang.Throwable -> L13
            r1.<init>()     // Catch: java.lang.Throwable -> L13
            p364re.a.f74947c = r1     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r1 = move-exception
            goto L17
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            goto L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r1
        L19:
            re.a r0 = p364re.a.f74947c
            p283ne.C5538m.h(r0)
            return r0
    }

    public final boolean a(android.content.Context r9, android.content.Intent r10, android.content.ServiceConnection r11, int r12) {
            r8 = this;
            java.lang.Class r0 = r9.getClass()
            java.lang.String r3 = r0.getName()
            r7 = 0
            r1 = r8
            r2 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            boolean r8 = r1.d(r2, r3, r4, r5, r6, r7)
            return r8
    }

    public final void c(android.content.Context r2, android.content.ServiceConnection r3) {
            r1 = this;
            boolean r0 = r3 instanceof p283ne.g0
            if (r0 != 0) goto L1e
            java.util.concurrent.ConcurrentHashMap r1 = r1.f74948a
            boolean r0 = r1.containsKey(r3)
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r1.get(r3)     // Catch: java.lang.Throwable -> L19
            android.content.ServiceConnection r0 = (android.content.ServiceConnection) r0     // Catch: java.lang.Throwable -> L19
            r2.unbindService(r0)     // Catch: java.lang.Throwable -> L15 java.lang.Throwable -> L19
        L15:
            r1.remove(r3)
            return
        L19:
            r2 = move-exception
            r1.remove(r3)
            throw r2
        L1e:
            r2.unbindService(r3)     // Catch: java.lang.Throwable -> L21
        L21:
            return
    }

    public final boolean d(android.content.Context r4, java.lang.String r5, android.content.Intent r6, android.content.ServiceConnection r7, int r8, java.util.concurrent.Executor r9) {
            r3 = this;
            android.content.ComponentName r0 = r6.getComponent()
            r1 = 0
            if (r0 != 0) goto L8
            goto L21
        L8:
            java.lang.String r0 = r0.getPackageName()
            java.lang.String r2 = "com.google.android.gms"
            r2.equals(r0)
            ue.b r2 = p423ue.c.a(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L21
            android.content.pm.ApplicationInfo r0 = r2.a(r1, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L21
            int r0 = r0.flags     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L21
            r2 = 2097152(0x200000, float:2.938736E-39)
            r0 = r0 & r2
            if (r0 == 0) goto L21
            return r1
        L21:
            boolean r0 = r7 instanceof p283ne.g0
            r2 = 0
            if (r0 != 0) goto L5a
            java.util.concurrent.ConcurrentHashMap r3 = r3.f74948a
            java.lang.Object r0 = r3.putIfAbsent(r7, r7)
            android.content.ServiceConnection r0 = (android.content.ServiceConnection) r0
            if (r0 == 0) goto L3f
            if (r7 == r0) goto L3f
            java.lang.String r0 = r6.getAction()
            java.lang.Object[] r5 = new java.lang.Object[]{r7, r5, r0}
            java.lang.String r0 = "Duplicate binding with the same ServiceConnection: %s, %s, %s."
            java.lang.String.format(r0, r5)
        L3f:
            if (r9 != 0) goto L42
            r9 = r2
        L42:
            if (r9 == 0) goto L4b
            boolean r4 = r4.bindService(r6, r8, r9, r7)     // Catch: java.lang.Throwable -> L49
            goto L4f
        L49:
            r4 = move-exception
            goto L56
        L4b:
            boolean r4 = r4.bindService(r6, r7, r8)     // Catch: java.lang.Throwable -> L49
        L4f:
            if (r4 == 0) goto L52
            goto L6a
        L52:
            r3.remove(r7, r7)
            return r1
        L56:
            r3.remove(r7, r7)
            throw r4
        L5a:
            if (r9 != 0) goto L5d
            r9 = r2
        L5d:
            if (r9 == 0) goto L65
            boolean r3 = r4.bindService(r6, r8, r9, r7)
        L63:
            r4 = r3
            goto L6a
        L65:
            boolean r3 = r4.bindService(r6, r7, r8)
            goto L63
        L6a:
            return r4
    }
}
