package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U implements android.content.ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p283ne.AbstractC5527b f65927b;

    public U(p283ne.AbstractC5527b r1, int r2) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f65927b = r1
            r0.f65926a = r2
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r4, android.os.IBinder r5) {
            r3 = this;
            if (r5 != 0) goto L28
            ne.b r3 = r3.f65927b
            java.lang.Object r4 = r3.f65956h
            monitor-enter(r4)
            int r5 = r3.f65938L     // Catch: java.lang.Throwable -> L25
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L25
            r4 = 3
            if (r5 != r4) goto L12
            r4 = 1
            r3.f65946Y = r4
            r4 = 5
            goto L13
        L12:
            r4 = 4
        L13:
            ne.Q r5 = r3.f65955g
            java.util.concurrent.atomic.AtomicInteger r3 = r3.f65949a0
            int r3 = r3.get()
            r0 = 16
            android.os.Message r3 = r5.obtainMessage(r4, r3, r0)
            r5.sendMessage(r3)
            return
        L25:
            r3 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L25
            throw r3
        L28:
            ne.b r4 = r3.f65927b
            java.lang.Object r0 = r4.f65957j
            monitor-enter(r0)
            java.lang.String r1 = "com.google.android.gms.common.internal.IGmsServiceBroker"
            android.os.IInterface r1 = r5.queryLocalInterface(r1)     // Catch: java.lang.Throwable -> L3c
            if (r1 == 0) goto L3e
            boolean r2 = r1 instanceof p283ne.InterfaceC5535j     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L3e
            ne.j r1 = (p283ne.InterfaceC5535j) r1     // Catch: java.lang.Throwable -> L3c
            goto L43
        L3c:
            r3 = move-exception
            goto L60
        L3e:
            ne.I r1 = new ne.I     // Catch: java.lang.Throwable -> L3c
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L3c
        L43:
            r4.f65958k = r1     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            ne.b r4 = r3.f65927b
            int r3 = r3.f65926a
            r4.getClass()
            ne.W r5 = new ne.W
            r0 = 0
            r1 = 0
            r5.<init>(r4, r0, r1)
            ne.Q r4 = r4.f65955g
            r0 = 7
            r1 = -1
            android.os.Message r3 = r4.obtainMessage(r0, r3, r1, r5)
            r4.sendMessage(r3)
            return
        L60:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3c
            throw r3
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r3) {
            r2 = this;
            ne.b r3 = r2.f65927b
            java.lang.Object r0 = r3.f65957j
            monitor-enter(r0)
            r1 = 0
            r3.f65958k = r1     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            ne.b r3 = r2.f65927b
            int r2 = r2.f65926a
            ne.Q r3 = r3.f65955g
            r0 = 6
            r1 = 1
            android.os.Message r2 = r3.obtainMessage(r0, r2, r1)
            r3.sendMessage(r2)
            return
        L19:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r2
    }
}
