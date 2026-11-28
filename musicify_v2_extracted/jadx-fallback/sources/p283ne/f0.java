package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends p283ne.AbstractC5533h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f66008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.content.Context f66009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Ie.k f66010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p364re.a f66011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f66012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f66013i;

    public f0(android.content.Context r2, android.os.Looper r3) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f66008d = r0
            ne.e0 r0 = new ne.e0
            r0.<init>(r1)
            android.content.Context r2 = r2.getApplicationContext()
            r1.f66009e = r2
            Ie.k r2 = new Ie.k
            r2.<init>(r3, r0)
            android.os.Looper.getMainLooper()
            r1.f66010f = r2
            re.a r2 = p364re.a.b()
            r1.f66011g = r2
            r2 = 5000(0x1388, double:2.4703E-320)
            r1.f66012h = r2
            r2 = 300000(0x493e0, double:1.482197E-318)
            r1.f66013i = r2
            return
    }

    public final p206je.C5155b b(p283ne.c0 r6, p283ne.U r7, java.lang.String r8, java.util.concurrent.Executor r9) {
            r5 = this;
            java.util.HashMap r0 = r5.f66008d
            java.lang.String r1 = "Trying to bind a GmsServiceConnection that was already connected before.  config="
            monitor-enter(r0)
            java.lang.Object r2 = r0.get(r6)     // Catch: java.lang.Throwable -> L23
            ne.d0 r2 = (p283ne.d0) r2     // Catch: java.lang.Throwable -> L23
            r3 = 0
            if (r9 != 0) goto Lf
            r9 = r3
        Lf:
            if (r2 != 0) goto L25
            ne.d0 r2 = new ne.d0     // Catch: java.lang.Throwable -> L23
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L23
            java.util.HashMap r5 = r2.f65979a     // Catch: java.lang.Throwable -> L23
            r5.put(r7, r7)     // Catch: java.lang.Throwable -> L23
            je.b r5 = r2.a(r8, r9)     // Catch: java.lang.Throwable -> L23
            r0.put(r6, r2)     // Catch: java.lang.Throwable -> L23
            goto L4f
        L23:
            r5 = move-exception
            goto L80
        L25:
            Ie.k r5 = r5.f66010f     // Catch: java.lang.Throwable -> L23
            r4 = 0
            r5.removeMessages(r4, r6)     // Catch: java.lang.Throwable -> L23
            java.util.HashMap r5 = r2.f65979a     // Catch: java.lang.Throwable -> L23
            boolean r5 = r5.containsKey(r7)     // Catch: java.lang.Throwable -> L23
            if (r5 != 0) goto L61
            java.util.HashMap r5 = r2.f65979a     // Catch: java.lang.Throwable -> L23
            r5.put(r7, r7)     // Catch: java.lang.Throwable -> L23
            int r5 = r2.f65980b     // Catch: java.lang.Throwable -> L23
            r6 = 1
            if (r5 == r6) goto L47
            r6 = 2
            if (r5 == r6) goto L42
        L40:
            r5 = r3
            goto L4f
        L42:
            je.b r5 = r2.a(r8, r9)     // Catch: java.lang.Throwable -> L23
            goto L4f
        L47:
            android.content.ComponentName r5 = r2.f65984f     // Catch: java.lang.Throwable -> L23
            android.os.IBinder r6 = r2.f65982d     // Catch: java.lang.Throwable -> L23
            r7.onServiceConnected(r5, r6)     // Catch: java.lang.Throwable -> L23
            goto L40
        L4f:
            boolean r6 = r2.f65981c     // Catch: java.lang.Throwable -> L23
            if (r6 == 0) goto L57
            je.b r5 = p206je.C5155b.f61139f     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            return r5
        L57:
            if (r5 != 0) goto L5f
            je.b r5 = new je.b     // Catch: java.lang.Throwable -> L23
            r6 = -1
            r5.<init>(r6, r3, r3)     // Catch: java.lang.Throwable -> L23
        L5f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            return r5
        L61:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L23
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L23
            int r7 = r6.length()     // Catch: java.lang.Throwable -> L23
            int r7 = r7 + 81
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L23
            r8.append(r1)     // Catch: java.lang.Throwable -> L23
            r8.append(r6)     // Catch: java.lang.Throwable -> L23
            java.lang.String r6 = r8.toString()     // Catch: java.lang.Throwable -> L23
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L23
            throw r5     // Catch: java.lang.Throwable -> L23
        L80:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            throw r5
    }

    public final void c(p283ne.c0 r5, android.content.ServiceConnection r6) {
            r4 = this;
            java.lang.String r0 = "ServiceConnection must not be null"
            p283ne.C5538m.i(r6, r0)
            java.util.HashMap r0 = r4.f66008d
            java.lang.String r1 = "Trying to unbind a GmsServiceConnection  that was not bound before.  config="
            java.lang.String r2 = "Nonexistent connection status for service config: "
            monitor-enter(r0)
            java.lang.Object r3 = r0.get(r5)     // Catch: java.lang.Throwable -> L38
            ne.d0 r3 = (p283ne.d0) r3     // Catch: java.lang.Throwable -> L38
            if (r3 == 0) goto L5b
            java.util.HashMap r2 = r3.f65979a     // Catch: java.lang.Throwable -> L38
            boolean r2 = r2.containsKey(r6)     // Catch: java.lang.Throwable -> L38
            if (r2 == 0) goto L3c
            java.util.HashMap r1 = r3.f65979a     // Catch: java.lang.Throwable -> L38
            r1.remove(r6)     // Catch: java.lang.Throwable -> L38
            java.util.HashMap r6 = r3.f65979a     // Catch: java.lang.Throwable -> L38
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L3a
            Ie.k r6 = r4.f66010f     // Catch: java.lang.Throwable -> L38
            r1 = 0
            android.os.Message r5 = r6.obtainMessage(r1, r5)     // Catch: java.lang.Throwable -> L38
            Ie.k r6 = r4.f66010f     // Catch: java.lang.Throwable -> L38
            long r1 = r4.f66012h     // Catch: java.lang.Throwable -> L38
            r6.sendMessageDelayed(r5, r1)     // Catch: java.lang.Throwable -> L38
            goto L3a
        L38:
            r4 = move-exception
            goto L7a
        L3a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L38
            return
        L3c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L38
            int r6 = r5.length()     // Catch: java.lang.Throwable -> L38
            int r6 = r6 + 76
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L38
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L38
            r2.append(r1)     // Catch: java.lang.Throwable -> L38
            r2.append(r5)     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L38
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L38
            throw r4     // Catch: java.lang.Throwable -> L38
        L5b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L38
            int r6 = r5.length()     // Catch: java.lang.Throwable -> L38
            int r6 = r6 + 50
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L38
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L38
            r1.append(r2)     // Catch: java.lang.Throwable -> L38
            r1.append(r5)     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Throwable -> L38
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L38
            throw r4     // Catch: java.lang.Throwable -> L38
        L7a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L38
            throw r4
    }
}
