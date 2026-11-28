package p060ce;

/* JADX INFO: renamed from: ce.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3210j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p146ge.C4993b f37271c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p060ce.F f37272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f37273b;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "SessionManager"
            r0.<init>(r2, r1)
            p060ce.C3210j.f37271c = r0
            return
    }

    public C3210j(p060ce.F r1, android.content.Context r2) {
            r0 = this;
            r0.<init>()
            r0.f37272a = r1
            r0.f37273b = r2
            return
    }

    public final <T extends p060ce.AbstractC3209i> void a(p060ce.InterfaceC3211k<T> r2, java.lang.Class<T> r3) throws java.lang.NullPointerException {
            r1 = this;
            if (r2 == 0) goto L26
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            ce.F r1 = r1.f37272a     // Catch: android.os.RemoteException -> L12
            ce.K r0 = new ce.K     // Catch: android.os.RemoteException -> L12
            r0.<init>(r2, r3)     // Catch: android.os.RemoteException -> L12
            r1.T0(r0)     // Catch: android.os.RemoteException -> L12
            return
        L12:
            java.lang.Class<ce.F> r1 = p060ce.F.class
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r2 = "addSessionManagerListener"
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r1}
            java.lang.String r2 = "Unable to call %s on %s."
            ge.b r3 = p060ce.C3210j.f37271c
            r3.b(r2, r1)
            return
        L26:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "SessionManagerListener can't be null"
            r1.<init>(r2)
            throw r1
    }

    public final void b(boolean r4) {
            r3 = this;
            ge.b r0 = p060ce.C3210j.f37271c
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)
            java.lang.String r1 = "End session for %s"
            android.content.Context r2 = r3.f37273b     // Catch: android.os.RemoteException -> L1c
            java.lang.String r2 = r2.getPackageName()     // Catch: android.os.RemoteException -> L1c
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: android.os.RemoteException -> L1c
            r0.c(r1, r2)     // Catch: android.os.RemoteException -> L1c
            ce.F r3 = r3.f37272a     // Catch: android.os.RemoteException -> L1c
            r3.u3(r4)     // Catch: android.os.RemoteException -> L1c
            return
        L1c:
            java.lang.Class<ce.F> r3 = p060ce.F.class
            java.lang.String r3 = r3.getSimpleName()
            java.lang.String r4 = "endCurrentSession"
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r3}
            java.lang.String r4 = "Unable to call %s on %s."
            r0.b(r4, r3)
            return
    }

    public final p060ce.C3205e c() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            ce.i r1 = r1.d()
            if (r1 == 0) goto L12
            boolean r0 = r1 instanceof p060ce.C3205e
            if (r0 == 0) goto L12
            ce.e r1 = (p060ce.C3205e) r1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final p060ce.AbstractC3209i d() {
            r2 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            ce.F r2 = r2.f37272a     // Catch: android.os.RemoteException -> L12
            ve.a r2 = r2.d()     // Catch: android.os.RemoteException -> L12
            java.lang.Object r2 = p441ve.b.j1(r2)     // Catch: android.os.RemoteException -> L12
            ce.i r2 = (p060ce.AbstractC3209i) r2     // Catch: android.os.RemoteException -> L12
            return r2
        L12:
            java.lang.Class<ce.F> r2 = p060ce.F.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r0 = "getWrappedCurrentSession"
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r2}
            java.lang.String r0 = "Unable to call %s on %s."
            ge.b r1 = p060ce.C3210j.f37271c
            r1.b(r0, r2)
            r2 = 0
            return r2
    }

    public final <T extends p060ce.AbstractC3209i> void e(p060ce.InterfaceC3211k<T> r2, java.lang.Class<T> r3) {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            if (r2 != 0) goto L8
            return
        L8:
            ce.F r1 = r1.f37272a     // Catch: android.os.RemoteException -> L13
            ce.K r0 = new ce.K     // Catch: android.os.RemoteException -> L13
            r0.<init>(r2, r3)     // Catch: android.os.RemoteException -> L13
            r1.g1(r0)     // Catch: android.os.RemoteException -> L13
            return
        L13:
            java.lang.Class<ce.F> r1 = p060ce.F.class
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r2 = "removeSessionManagerListener"
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r1}
            java.lang.String r2 = "Unable to call %s on %s."
            ge.b r3 = p060ce.C3210j.f37271c
            r3.b(r2, r1)
            return
    }
}
