package p060ce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X extends p038be.k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p060ce.C3205e f37218a;

    public /* synthetic */ X(p060ce.C3205e r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f37218a = r1
            r0.<init>()
            return
    }

    @Override // p038be.k0
    public final void a() {
            r3 = this;
            ce.e r3 = r3.f37218a
            ce.v r0 = r3.f37260e
            if (r0 != 0) goto L7
            goto L3b
        L7:
            de.h r0 = r3.f37265j     // Catch: android.os.RemoteException -> L14
            if (r0 == 0) goto Le
            r0.x()     // Catch: android.os.RemoteException -> L14
        Le:
            ce.v r0 = r3.f37260e     // Catch: android.os.RemoteException -> L14
            r0.o3()     // Catch: android.os.RemoteException -> L14
            goto L27
        L14:
            java.lang.Class<ce.v> r0 = p060ce.InterfaceC3221v.class
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "onConnected"
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}
            ge.b r1 = p060ce.C3205e.f37257n
            java.lang.String r2 = "Unable to call %s on %s."
            r1.b(r2, r0)
        L27:
            com.google.android.gms.internal.cast.n5 r3 = r3.f37267m
            if (r3 == 0) goto L3b
            com.google.android.gms.internal.cast.l0 r0 = new com.google.android.gms.internal.cast.l0
            r1 = 3
            r0.<init>(r1)
            com.google.android.gms.internal.cast.m0 r1 = new com.google.android.gms.internal.cast.m0
            r1.<init>(r0)
            com.google.android.gms.internal.cast.G6 r3 = r3.f53215a
            r3.a(r1)
        L3b:
            return
    }

    @Override // p038be.k0
    public final void b(int r3) {
            r2 = this;
            ce.e r2 = r2.f37218a
            ce.v r2 = r2.f37260e
            if (r2 != 0) goto L7
            return
        L7:
            je.b r0 = new je.b     // Catch: android.os.RemoteException -> L11
            r1 = 0
            r0.<init>(r3, r1, r1)     // Catch: android.os.RemoteException -> L11
            r2.G1(r0)     // Catch: android.os.RemoteException -> L11
            return
        L11:
            java.lang.Class<ce.v> r2 = p060ce.InterfaceC3221v.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = "onConnectionFailed"
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r2}
            ge.b r3 = p060ce.C3205e.f37257n
            java.lang.String r0 = "Unable to call %s on %s."
            r3.b(r0, r2)
            return
    }

    @Override // p038be.k0
    public final void c(int r2) {
            r1 = this;
            ce.e r1 = r1.f37218a
            ce.v r1 = r1.f37260e
            if (r1 != 0) goto L7
            return
        L7:
            r1.m(r2)     // Catch: android.os.RemoteException -> Lb
            return
        Lb:
            java.lang.Class<ce.v> r1 = p060ce.InterfaceC3221v.class
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r2 = "onConnectionSuspended"
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r1}
            ge.b r2 = p060ce.C3205e.f37257n
            java.lang.String r0 = "Unable to call %s on %s."
            r2.b(r0, r1)
            return
    }

    @Override // p038be.k0
    public final void d(int r3) {
            r2 = this;
            ce.e r2 = r2.f37218a
            ce.v r2 = r2.f37260e
            if (r2 != 0) goto L7
            return
        L7:
            je.b r0 = new je.b     // Catch: android.os.RemoteException -> L11
            r1 = 0
            r0.<init>(r3, r1, r1)     // Catch: android.os.RemoteException -> L11
            r2.G1(r0)     // Catch: android.os.RemoteException -> L11
            return
        L11:
            java.lang.Class<ce.v> r2 = p060ce.InterfaceC3221v.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = "onDisconnected"
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r2}
            ge.b r3 = p060ce.C3205e.f37257n
            java.lang.String r0 = "Unable to call %s on %s."
            r3.b(r0, r2)
            return
    }
}
