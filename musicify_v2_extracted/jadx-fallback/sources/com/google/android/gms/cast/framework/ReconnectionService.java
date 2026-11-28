package com.google.android.gms.cast.framework;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ReconnectionService extends android.app.Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p146ge.C4993b f52800b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p060ce.A f52801a;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "ReconnectionService"
            r0.<init>(r2, r1)
            com.google.android.gms.cast.framework.ReconnectionService.f52800b = r0
            return
    }

    public ReconnectionService() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.app.Service
    public final android.os.IBinder onBind(android.content.Intent r3) {
            r2 = this;
            ce.A r2 = r2.f52801a
            r0 = 0
            if (r2 == 0) goto L1d
            android.os.IBinder r2 = r2.n0(r3)     // Catch: android.os.RemoteException -> La
            return r2
        La:
            java.lang.Class<ce.A> r2 = p060ce.A.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = "onBind"
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r2}
            java.lang.String r3 = "Unable to call %s on %s."
            ge.b r1 = com.google.android.gms.cast.framework.ReconnectionService.f52800b
            r1.b(r3, r2)
        L1d:
            return r0
    }

    @Override // android.app.Service
    public final void onCreate() {
            r6 = this;
            java.lang.String r0 = "getWrappedThis"
            java.lang.String r1 = "Unable to call %s on %s."
            ce.b r2 = p060ce.C3202b.e(r6)
            ce.j r3 = r2.c()
            r3.getClass()
            r4 = 0
            ce.F r3 = r3.f37272a     // Catch: android.os.RemoteException -> L17
            ve.a r3 = r3.n()     // Catch: android.os.RemoteException -> L17
            goto L27
        L17:
            java.lang.Class<ce.F> r3 = p060ce.F.class
            java.lang.String r3 = r3.getSimpleName()
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}
            ge.b r5 = p060ce.C3210j.f37271c
            r5.b(r1, r3)
            r3 = r4
        L27:
            java.lang.String r5 = "Must be called from the main thread."
            p283ne.C5538m.d(r5)
            ce.n r2 = r2.f37227d
            r2.getClass()
            ce.x r2 = r2.f37278a     // Catch: android.os.RemoteException -> L38
            ve.a r0 = r2.d()     // Catch: android.os.RemoteException -> L38
            goto L48
        L38:
            java.lang.Class<ce.x> r2 = p060ce.InterfaceC3223x.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2}
            ge.b r2 = p060ce.C3214n.f37277b
            r2.b(r1, r0)
            r0 = r4
        L48:
            ge.b r2 = com.google.android.gms.internal.cast.G.f52907a
            if (r3 == 0) goto L72
            if (r0 != 0) goto L4f
            goto L72
        L4f:
            android.content.Context r2 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L61
            com.google.android.gms.internal.cast.L r2 = com.google.android.gms.internal.cast.G.a(r2)     // Catch: java.lang.Throwable -> L61
            ve.b r5 = new ve.b     // Catch: java.lang.Throwable -> L61
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L61
            ce.A r4 = r2.h0(r5, r3, r0)     // Catch: java.lang.Throwable -> L61
            goto L72
        L61:
            java.lang.Class<com.google.android.gms.internal.cast.L> r0 = com.google.android.gms.internal.cast.L.class
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r2 = "newReconnectionServiceImpl"
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0}
            ge.b r2 = com.google.android.gms.internal.cast.G.f52907a
            r2.b(r1, r0)
        L72:
            r6.f52801a = r4
            if (r4 == 0) goto L8e
            r4.y3()     // Catch: android.os.RemoteException -> L7a
            goto L8b
        L7a:
            java.lang.Class<ce.A> r0 = p060ce.A.class
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r2 = "onCreate"
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0}
            ge.b r2 = com.google.android.gms.cast.framework.ReconnectionService.f52800b
            r2.b(r1, r0)
        L8b:
            super.onCreate()
        L8e:
            return
    }

    @Override // android.app.Service
    public final void onDestroy() {
            r3 = this;
            ce.A r0 = r3.f52801a
            if (r0 == 0) goto L1e
            r0.g()     // Catch: android.os.RemoteException -> L8
            goto L1b
        L8:
            java.lang.Class<ce.A> r0 = p060ce.A.class
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "onDestroy"
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}
            java.lang.String r1 = "Unable to call %s on %s."
            ge.b r2 = com.google.android.gms.cast.framework.ReconnectionService.f52800b
            r2.b(r1, r0)
        L1b:
            super.onDestroy()
        L1e:
            return
    }

    @Override // android.app.Service
    public final int onStartCommand(android.content.Intent r2, int r3, int r4) {
            r1 = this;
            ce.A r1 = r1.f52801a
            r0 = 2
            if (r1 == 0) goto L1d
            int r1 = r1.S1(r3, r4, r2)     // Catch: android.os.RemoteException -> La
            return r1
        La:
            java.lang.Class<ce.A> r1 = p060ce.A.class
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r2 = "onStartCommand"
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r1}
            java.lang.String r2 = "Unable to call %s on %s."
            ge.b r3 = com.google.android.gms.cast.framework.ReconnectionService.f52800b
            r3.b(r2, r1)
        L1d:
            return r0
    }
}
