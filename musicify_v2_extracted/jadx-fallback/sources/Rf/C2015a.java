package Rf;

/* JADX INFO: renamed from: Rf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2015a extends Rf.C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.os.IBinder f18254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Rf.ServiceConnectionC2017c f18255c;

    public C2015a(Rf.ServiceConnectionC2017c r1, android.os.IBinder r2) {
            r0 = this;
            r0.f18254b = r2
            r0.f18255c = r1
            r0.<init>()
            return
    }

    @Override // Rf.C
    public final void b() {
            r5 = this;
            Rf.c r0 = r5.f18255c
            Rf.d r0 = r0.f18257a
            E5.c r1 = r0.f18267i
            r1.getClass()
            int r1 = Rf.x.f18296f
            android.os.IBinder r5 = r5.f18254b
            if (r5 != 0) goto L11
            r5 = 0
            goto L25
        L11:
            java.lang.String r1 = "com.google.android.play.core.integrity.protocol.IExpressIntegrityService"
            android.os.IInterface r1 = r5.queryLocalInterface(r1)
            boolean r2 = r1 instanceof Rf.y
            if (r2 == 0) goto L1f
            r5 = r1
            Rf.y r5 = (Rf.y) r5
            goto L25
        L1f:
            Rf.w r1 = new Rf.w
            r1.<init>(r5)
            r5 = r1
        L25:
            r0.f18271n = r5
            r5 = 0
            java.lang.Object[] r1 = new java.lang.Object[r5]
            Rf.B r2 = r0.f18260b
            java.lang.String r3 = "linkToDeath"
            r2.b(r3, r1)
            Rf.y r1 = r0.f18271n     // Catch: android.os.RemoteException -> L3d
            android.os.IBinder r1 = r1.asBinder()     // Catch: android.os.RemoteException -> L3d
            Rf.D r3 = r0.f18269k     // Catch: android.os.RemoteException -> L3d
            r1.linkToDeath(r3, r5)     // Catch: android.os.RemoteException -> L3d
            goto L45
        L3d:
            r1 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r5]
            java.lang.String r4 = "linkToDeath failed"
            r2.a(r1, r4, r3)
        L45:
            r0.f18265g = r5
            java.util.ArrayList r5 = r0.f18262d
            java.util.Iterator r0 = r5.iterator()
        L4d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5d
            java.lang.Object r1 = r0.next()
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            r1.run()
            goto L4d
        L5d:
            r5.clear()
            return
    }
}
