package N5;

/* JADX INFO: renamed from: N5.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1665p implements T5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.os.PowerManager.WakeLock f13099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f13100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.a f13101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V5.c f13102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.impl.WorkDatabase f13103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.HashMap f13104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.HashMap f13105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.HashMap f13106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.HashSet f13107i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.ArrayList f13108j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.Object f13109k;

    static {
            java.lang.String r0 = "Processor"
            M5.r.b(r0)
            return
    }

    public C1665p(android.content.Context r1, androidx.work.a r2, V5.c r3, androidx.work.impl.WorkDatabase r4) {
            r0 = this;
            r0.<init>()
            r0.f13100b = r1
            r0.f13101c = r2
            r0.f13102d = r3
            r0.f13103e = r4
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f13105g = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f13104f = r1
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r0.f13107i = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f13108j = r1
            r1 = 0
            r0.f13099a = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f13109k = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f13106h = r1
            return
    }

    public static boolean d(N5.j0 r1, int r2) {
            if (r1 == 0) goto L15
            Nj.t0 r1 = r1.f13062m
            N5.d0 r0 = new N5.d0
            r0.<init>(r2)
            r1.Q(r0)
            M5.r r1 = M5.r.a()
            r1.getClass()
            r1 = 1
            return r1
        L15:
            M5.r r1 = M5.r.a()
            r1.getClass()
            r1 = 0
            return r1
    }

    public final void a(N5.InterfaceC1651b r2) {
            r1 = this;
            java.lang.Object r0 = r1.f13109k
            monitor-enter(r0)
            java.util.ArrayList r1 = r1.f13108j     // Catch: java.lang.Throwable -> La
            r1.add(r2)     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            return
        La:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            throw r1
    }

    public final N5.j0 b(java.lang.String r5) {
            r4 = this;
            java.util.HashMap r0 = r4.f13104f
            java.lang.Object r0 = r0.remove(r5)
            N5.j0 r0 = (N5.j0) r0
            if (r0 == 0) goto Lc
            r1 = 1
            goto Ld
        Lc:
            r1 = 0
        Ld:
            if (r1 != 0) goto L17
            java.util.HashMap r0 = r4.f13105g
            java.lang.Object r0 = r0.remove(r5)
            N5.j0 r0 = (N5.j0) r0
        L17:
            java.util.HashMap r2 = r4.f13106h
            r2.remove(r5)
            if (r1 == 0) goto L57
            java.lang.Object r5 = r4.f13109k
            monitor-enter(r5)
            java.util.HashMap r1 = r4.f13104f     // Catch: java.lang.Throwable -> L51
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto L53
            android.content.Context r1 = r4.f13100b     // Catch: java.lang.Throwable -> L51
            int r2 = T5.b.f21139k     // Catch: java.lang.Throwable -> L51
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Throwable -> L51
            java.lang.Class<androidx.work.impl.foreground.SystemForegroundService> r3 = androidx.work.impl.foreground.SystemForegroundService.class
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L51
            java.lang.String r1 = "ACTION_STOP_FOREGROUND"
            r2.setAction(r1)     // Catch: java.lang.Throwable -> L51
            android.content.Context r1 = r4.f13100b     // Catch: java.lang.Throwable -> L3f
            r1.startService(r2)     // Catch: java.lang.Throwable -> L3f
            goto L46
        L3f:
            M5.r r1 = M5.r.a()     // Catch: java.lang.Throwable -> L51
            r1.getClass()     // Catch: java.lang.Throwable -> L51
        L46:
            android.os.PowerManager$WakeLock r1 = r4.f13099a     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto L53
            r1.release()     // Catch: java.lang.Throwable -> L51
            r1 = 0
            r4.f13099a = r1     // Catch: java.lang.Throwable -> L51
            goto L53
        L51:
            r4 = move-exception
            goto L55
        L53:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L51
            goto L57
        L55:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L51
            throw r4
        L57:
            return r0
    }

    public final N5.j0 c(java.lang.String r2) {
            r1 = this;
            java.util.HashMap r0 = r1.f13104f
            java.lang.Object r0 = r0.get(r2)
            N5.j0 r0 = (N5.j0) r0
            if (r0 != 0) goto L13
            java.util.HashMap r1 = r1.f13105g
            java.lang.Object r1 = r1.get(r2)
            N5.j0 r1 = (N5.j0) r1
            return r1
        L13:
            return r0
    }
}
