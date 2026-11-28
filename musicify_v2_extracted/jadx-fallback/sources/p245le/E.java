package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.content.Context f64345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.g f64346b;

    public E(A0.g r1) {
            r0 = this;
            r0.<init>()
            r0.f64346b = r1
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r3, android.content.Intent r4) {
            r2 = this;
            android.net.Uri r3 = r4.getData()
            r4 = 0
            if (r3 == 0) goto Lc
            java.lang.String r3 = r3.getSchemeSpecificPart()
            goto Ld
        Lc:
            r3 = r4
        Ld:
            java.lang.String r0 = "com.google.android.gms"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L4e
            A0.g r3 = r2.f64346b
            java.lang.Object r0 = r3.f105b
            le.b0 r0 = (p245le.b0) r0
            le.c0 r0 = r0.f64394b
            java.util.concurrent.atomic.AtomicReference r1 = r0.f64396c
            r1.set(r4)
            le.s r0 = (p245le.C5413s) r0
            le.e r0 = r0.f64454g
            Ge.f r0 = r0.f64403H
            r1 = 3
            android.os.Message r1 = r0.obtainMessage(r1)
            r0.sendMessage(r1)
            java.lang.Object r3 = r3.f104a
            android.app.AlertDialog r3 = (android.app.AlertDialog) r3
            boolean r0 = r3.isShowing()
            if (r0 == 0) goto L3d
            r3.dismiss()
        L3d:
            monitor-enter(r2)
            android.content.Context r3 = r2.f64345a     // Catch: java.lang.Throwable -> L46
            if (r3 == 0) goto L48
            r3.unregisterReceiver(r2)     // Catch: java.lang.Throwable -> L46
            goto L48
        L46:
            r3 = move-exception
            goto L4c
        L48:
            r2.f64345a = r4     // Catch: java.lang.Throwable -> L46
            monitor-exit(r2)
            return
        L4c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L46
            throw r3
        L4e:
            return
    }
}
