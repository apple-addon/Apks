package Te;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p283ne.AbstractC5532g<Te.f> implements Se.f {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final boolean f21455f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final p283ne.C5529d f21456g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final android.os.Bundle f21457h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final java.lang.Integer f21458i0;

    public a(android.content.Context r8, android.os.Looper r9, p283ne.C5529d r10, android.os.Bundle r11, ke.g.a r12, ke.g.b r13) {
            r7 = this;
            r3 = 44
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7 = 1
            r0.f21455f0 = r7
            r0.f21456g0 = r4
            r0.f21457h0 = r11
            java.lang.Integer r7 = r4.f65974h
            r0.f21458i0 = r7
            return
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String A() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.signin.internal.ISignInService"
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.lang.String B() {
            r0 = this;
            java.lang.String r0 = "com.google.android.gms.signin.service.START"
            return r0
    }

    @Override // Se.f
    public final void f() {
            r1 = this;
            ne.b$d r0 = new ne.b$d
            r0.<init>(r1)
            r1.l(r0)
            return
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final boolean g() {
            r0 = this;
            boolean r0 = r0.f21455f0
            return r0
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
            r0 = this;
            r0 = 12451000(0xbdfcb8, float:1.7447567E-38)
            return r0
    }

    @Override // Se.f
    public final void p(p245le.O r8) {
            r7 = this;
            r0 = 1
            r1 = 0
            ne.d r2 = r7.f21456g0     // Catch: android.os.RemoteException -> L72
            android.accounts.Account r2 = r2.f65967a     // Catch: android.os.RemoteException -> L72
            java.lang.String r3 = "<<default account>>"
            if (r2 == 0) goto Lb
            goto L12
        Lb:
            android.accounts.Account r2 = new android.accounts.Account     // Catch: android.os.RemoteException -> L72
            java.lang.String r4 = "com.google"
            r2.<init>(r3, r4)     // Catch: android.os.RemoteException -> L72
        L12:
            java.lang.String r4 = r2.name     // Catch: android.os.RemoteException -> L72
            boolean r3 = r3.equals(r4)     // Catch: android.os.RemoteException -> L72
            if (r3 == 0) goto L25
            android.content.Context r3 = r7.f65951c     // Catch: android.os.RemoteException -> L72
            ae.b r3 = p016ae.b.a(r3)     // Catch: android.os.RemoteException -> L72
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r3 = r3.b()     // Catch: android.os.RemoteException -> L72
            goto L26
        L25:
            r3 = r1
        L26:
            ne.D r4 = new ne.D     // Catch: android.os.RemoteException -> L72
            java.lang.Integer r5 = r7.f21458i0     // Catch: android.os.RemoteException -> L72
            p283ne.C5538m.h(r5)     // Catch: android.os.RemoteException -> L72
            int r5 = r5.intValue()     // Catch: android.os.RemoteException -> L72
            r6 = 2
            r4.<init>(r6, r2, r5, r3)     // Catch: android.os.RemoteException -> L72
            android.os.IInterface r7 = r7.z()     // Catch: android.os.RemoteException -> L72
            Te.f r7 = (Te.f) r7     // Catch: android.os.RemoteException -> L72
            Te.i r2 = new Te.i     // Catch: android.os.RemoteException -> L72
            r2.<init>(r0, r4)     // Catch: android.os.RemoteException -> L72
            android.os.Parcel r3 = android.os.Parcel.obtain()     // Catch: android.os.RemoteException -> L72
            java.lang.String r4 = r7.f5397g     // Catch: android.os.RemoteException -> L72
            r3.writeInterfaceToken(r4)     // Catch: android.os.RemoteException -> L72
            int r4 = Ge.c.f5398a     // Catch: android.os.RemoteException -> L72
            r3.writeInt(r0)     // Catch: android.os.RemoteException -> L72
            r4 = 0
            r2.writeToParcel(r3, r4)     // Catch: android.os.RemoteException -> L72
            r3.writeStrongBinder(r8)     // Catch: android.os.RemoteException -> L72
            android.os.Parcel r2 = android.os.Parcel.obtain()     // Catch: android.os.RemoteException -> L72
            android.os.IBinder r7 = r7.f5396f     // Catch: java.lang.Throwable -> L6a
            r5 = 12
            r7.transact(r5, r3, r2, r4)     // Catch: java.lang.Throwable -> L6a
            r2.readException()     // Catch: java.lang.Throwable -> L6a
            r3.recycle()     // Catch: android.os.RemoteException -> L72
            r2.recycle()     // Catch: android.os.RemoteException -> L72
            return
        L6a:
            r7 = move-exception
            r3.recycle()     // Catch: android.os.RemoteException -> L72
            r2.recycle()     // Catch: android.os.RemoteException -> L72
            throw r7     // Catch: android.os.RemoteException -> L72
        L72:
            Te.k r7 = new Te.k     // Catch: android.os.RemoteException -> L88
            je.b r2 = new je.b     // Catch: android.os.RemoteException -> L88
            r3 = 8
            r2.<init>(r3, r1, r1)     // Catch: android.os.RemoteException -> L88
            r7.<init>(r0, r2, r1)     // Catch: android.os.RemoteException -> L88
            le.N r0 = new le.N     // Catch: android.os.RemoteException -> L88
            r0.<init>(r8, r7)     // Catch: android.os.RemoteException -> L88
            Ge.f r7 = r8.f64368g     // Catch: android.os.RemoteException -> L88
            r7.post(r0)     // Catch: android.os.RemoteException -> L88
        L88:
            return
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.IInterface s(android.os.IBinder r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.String r2 = "com.google.android.gms.signin.internal.ISignInService"
            android.os.IInterface r0 = r3.queryLocalInterface(r2)
            boolean r1 = r0 instanceof Te.f
            if (r1 == 0) goto L11
            Te.f r0 = (Te.f) r0
            return r0
        L11:
            Te.f r0 = new Te.f
            r0.<init>(r3, r2)
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final android.os.Bundle x() {
            r3 = this;
            ne.d r0 = r3.f21456g0
            java.lang.String r1 = r0.f65971e
            android.content.Context r2 = r3.f65951c
            java.lang.String r2 = r2.getPackageName()
            boolean r1 = r2.equals(r1)
            android.os.Bundle r3 = r3.f21457h0
            if (r1 != 0) goto L19
            java.lang.String r1 = "com.google.android.gms.signin.internal.realClientPackageName"
            java.lang.String r0 = r0.f65971e
            r3.putString(r1, r0)
        L19:
            return r3
    }
}
