package Me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends Me.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.os.IBinder f12467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Me.m f12468c;

    public k(Me.m r1, android.os.IBinder r2) {
            r0 = this;
            r0.f12467b = r2
            r0.f12468c = r1
            r0.<init>()
            return
    }

    @Override // Me.e
    public final void b() {
            r5 = this;
            int r0 = Lf.b.a.f11733f
            android.os.IBinder r0 = r5.f12467b
            if (r0 != 0) goto L8
            r0 = 0
            goto L1c
        L8:
            java.lang.String r1 = "com.google.android.play.agesignals.protocol.IAgeSignalsService"
            android.os.IInterface r1 = r0.queryLocalInterface(r1)
            boolean r2 = r1 instanceof Lf.b
            if (r2 == 0) goto L16
            r0 = r1
            Lf.b r0 = (Lf.b) r0
            goto L1c
        L16:
            Lf.b$a$a r1 = new Lf.b$a$a
            r1.<init>(r0)
            r0 = r1
        L1c:
            Me.m r5 = r5.f12468c
            Me.n r5 = r5.f12470a
            r5.f12483m = r0
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            Me.d r2 = r5.f12473b
            java.lang.String r3 = "linkToDeath"
            r2.c(r3, r1)
            Lf.b r1 = r5.f12483m     // Catch: android.os.RemoteException -> L38
            android.os.IBinder r1 = r1.asBinder()     // Catch: android.os.RemoteException -> L38
            Me.f r3 = r5.f12481j     // Catch: android.os.RemoteException -> L38
            r1.linkToDeath(r3, r0)     // Catch: android.os.RemoteException -> L38
            goto L40
        L38:
            r1 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r0]
            java.lang.String r4 = "linkToDeath failed"
            r2.b(r1, r4, r3)
        L40:
            r5.f12478g = r0
            java.util.ArrayList r5 = r5.f12475d
            java.util.Iterator r0 = r5.iterator()
        L48:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L58
            java.lang.Object r1 = r0.next()
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            r1.run()
            goto L48
        L58:
            r5.clear()
            return
    }
}
