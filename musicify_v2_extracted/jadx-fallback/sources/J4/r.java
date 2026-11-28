package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface r extends android.os.IInterface {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends android.os.Binder implements J4.r {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f8976f = 0;

        /* JADX INFO: renamed from: J4.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0074a implements J4.r {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public android.os.IBinder f8977f;

            @Override // J4.r
            public final void A2(J4.InterfaceC1449q r3, int r4, boolean r5, int r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    r3 = 1
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r6)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L22
                    r4 = 3054(0xbee, float:4.28E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void B1(J4.InterfaceC1449q r3, int r4, int r5, android.os.Bundle r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L22
                    J4.r.b.b(r0, r6)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 1
                    r4 = 3030(0xbd6, float:4.246E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void B2(J4.InterfaceC1449q r3, int r4, android.os.Bundle r5, long r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    J4.r.b.b(r0, r5)     // Catch: java.lang.Throwable -> L22
                    r0.writeLong(r6)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 1
                    r4 = 3008(0xbc0, float:4.215E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void B3(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3004(0xbbc, float:4.21E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void F(J4.InterfaceC1449q r3, int r4, int r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 0
                    r4 = 1
                    r5 = 3019(0xbcb, float:4.23E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void F1(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3040(0xbe0, float:4.26E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void G2(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3026(0xbd2, float:4.24E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void H(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3035(0xbdb, float:4.253E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void H0(J4.InterfaceC1449q r3, int r4, int r5, long r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L22
                    r0.writeLong(r6)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 0
                    r4 = 1
                    r5 = 3039(0xbdf, float:4.259E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void H1(J4.InterfaceC1449q r3, int r4, int r5, int r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r6)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 0
                    r4 = 1
                    r5 = 3020(0xbcc, float:4.232E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void I1(J4.InterfaceC1449q r2, int r3, android.os.IBinder r4, boolean r5) throws android.os.RemoteException {
                    r1 = this;
                    android.os.Parcel r5 = android.os.Parcel.obtain()
                    java.lang.String r0 = "androidx.media3.session.IMediaSession"
                    r5.writeInterfaceToken(r0)     // Catch: java.lang.Throwable -> L22
                    r5.writeStrongInterface(r2)     // Catch: java.lang.Throwable -> L22
                    r5.writeInt(r3)     // Catch: java.lang.Throwable -> L22
                    r5.writeStrongBinder(r4)     // Catch: java.lang.Throwable -> L22
                    r2 = 1
                    r5.writeInt(r2)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r1 = r1.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 3011(0xbc3, float:4.22E-42)
                    r4 = 0
                    r1.transact(r3, r5, r4, r2)     // Catch: java.lang.Throwable -> L22
                    r5.recycle()
                    return
                L22:
                    r1 = move-exception
                    r5.recycle()
                    throw r1
            }

            @Override // J4.r
            public final void I2(J4.InterfaceC1449q r3, int r4, boolean r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r4 = 3013(0xbc5, float:4.222E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void J1(J4.InterfaceC1449q r3, int r4, int r5, int r6, android.os.IBinder r7) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L25
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r6)     // Catch: java.lang.Throwable -> L25
                    r0.writeStrongBinder(r7)     // Catch: java.lang.Throwable -> L25
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L25
                    r3 = 1
                    r4 = 3056(0xbf0, float:4.282E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L25
                    r0.recycle()
                    return
                L25:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void K1(J4.InterfaceC1449q r3, int r4, android.os.Bundle r5, android.os.Bundle r6, boolean r7) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L25
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L25
                    J4.r.b.b(r0, r5)     // Catch: java.lang.Throwable -> L25
                    J4.r.b.b(r0, r6)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r7)     // Catch: java.lang.Throwable -> L25
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L25
                    r3 = 3060(0xbf4, float:4.288E-42)
                    r4 = 0
                    r5 = 1
                    r2.transact(r3, r0, r4, r5)     // Catch: java.lang.Throwable -> L25
                    r0.recycle()
                    return
                L25:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void L(J4.InterfaceC1449q r3, int r4, android.view.Surface r5, int r6, int r7) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L25
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L25
                    J4.r.b.b(r0, r5)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r6)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r7)     // Catch: java.lang.Throwable -> L25
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L25
                    r3 = 1
                    r4 = 3061(0xbf5, float:4.29E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L25
                    r0.recycle()
                    return
                L25:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void L3(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3047(0xbe7, float:4.27E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void M(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3042(0xbe2, float:4.263E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void N2(J4.InterfaceC1449q r3, int r4, int r5, int r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r6)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 0
                    r4 = 1
                    r5 = 3022(0xbce, float:4.235E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void O(J4.InterfaceC1449q r3, int r4, android.os.Bundle r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    J4.r.b.b(r0, r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r4 = 3027(0xbd3, float:4.242E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void O0(J4.InterfaceC1449q r3, int r4, int r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 0
                    r4 = 1
                    r5 = 3037(0xbdd, float:4.256E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void P0(J4.InterfaceC1449q r3, int r4, android.os.Bundle r5, android.os.Bundle r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    J4.r.b.b(r0, r5)     // Catch: java.lang.Throwable -> L22
                    J4.r.b.b(r0, r6)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 1
                    r4 = 3016(0xbc8, float:4.226E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void S(J4.InterfaceC1449q r3, int r4, int r5, int r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r6)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 0
                    r4 = 1
                    r5 = 3051(0xbeb, float:4.275E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void T2(J4.InterfaceC1449q r3, int r4, int r5, android.os.Bundle r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L22
                    J4.r.b.b(r0, r6)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 1
                    r4 = 3055(0xbef, float:4.281E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void U(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3041(0xbe1, float:4.261E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void U2(J4.InterfaceC1449q r3, int r4, int r5, int r6, int r7) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L25
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r6)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r7)     // Catch: java.lang.Throwable -> L25
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L25
                    r3 = 0
                    r4 = 1
                    r5 = 3023(0xbcf, float:4.236E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L25
                    r0.recycle()
                    return
                L25:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void V(J4.InterfaceC1449q r3, int r4, android.view.Surface r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    J4.r.b.b(r0, r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r4 = 3044(0xbe4, float:4.266E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void X(J4.InterfaceC1449q r3, int r4, int r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 0
                    r4 = 1
                    r5 = 3017(0xbc9, float:4.228E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void X2(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3043(0xbe3, float:4.264E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void Y(J4.InterfaceC1449q r3, int r4, android.os.IBinder r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongBinder(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r4 = 3031(0xbd7, float:4.247E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void a0(J4.InterfaceC1449q r3, int r4, boolean r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r4 = 3006(0xbbe, float:4.212E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // android.os.IInterface
            public final android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.f8977f
                    return r0
            }

            @Override // J4.r
            public final void b1(J4.InterfaceC1449q r3, int r4, int r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 0
                    r4 = 1
                    r5 = 3003(0xbbb, float:4.208E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void b3(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3059(0xbf3, float:4.287E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void c1(J4.InterfaceC1449q r3, int r4, android.os.Bundle r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    J4.r.b.b(r0, r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r4 = 3015(0xbc7, float:4.225E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void d1(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3024(0xbd0, float:4.238E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void e0(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3021(0xbcd, float:4.233E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void e1(J4.InterfaceC1449q r3, int r4, android.os.Bundle r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    J4.r.b.b(r0, r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r4 = 3007(0xbbf, float:4.214E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void e3(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3046(0xbe6, float:4.268E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void f0(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3036(0xbdc, float:4.254E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void f1(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3034(0xbda, float:4.252E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void f3(J4.InterfaceC1449q r2, int r3, android.os.Bundle r4, boolean r5) throws android.os.RemoteException {
                    r1 = this;
                    android.os.Parcel r5 = android.os.Parcel.obtain()
                    java.lang.String r0 = "androidx.media3.session.IMediaSession"
                    r5.writeInterfaceToken(r0)     // Catch: java.lang.Throwable -> L22
                    r5.writeStrongInterface(r2)     // Catch: java.lang.Throwable -> L22
                    r5.writeInt(r3)     // Catch: java.lang.Throwable -> L22
                    J4.r.b.b(r5, r4)     // Catch: java.lang.Throwable -> L22
                    r2 = 1
                    r5.writeInt(r2)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r1 = r1.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 3009(0xbc1, float:4.217E-42)
                    r4 = 0
                    r1.transact(r3, r5, r4, r2)     // Catch: java.lang.Throwable -> L22
                    r5.recycle()
                    return
                L22:
                    r1 = move-exception
                    r5.recycle()
                    throw r1
            }

            @Override // J4.r
            public final void g3(J4.InterfaceC1449q r3, int r4, float r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeFloat(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 0
                    r4 = 1
                    r5 = 3028(0xbd4, float:4.243E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void i0(J4.InterfaceC1449q r3, int r4, android.os.Bundle r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    J4.r.b.b(r0, r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r4 = 3033(0xbd9, float:4.25E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void j0(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3025(0xbd1, float:4.239E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void k2(J4.InterfaceC1449q r3, int r4, boolean r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r4 = 3018(0xbca, float:4.229E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void l2(J4.InterfaceC1449q r3, int r4, android.os.IBinder r5, int r6, long r7) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L25
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L25
                    r0.writeStrongBinder(r5)     // Catch: java.lang.Throwable -> L25
                    r0.writeInt(r6)     // Catch: java.lang.Throwable -> L25
                    r0.writeLong(r7)     // Catch: java.lang.Throwable -> L25
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L25
                    r3 = 1
                    r4 = 3012(0xbc4, float:4.221E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L25
                    r0.recycle()
                    return
                L25:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void p0(J4.InterfaceC1449q r3, int r4, android.os.Bundle r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    J4.r.b.b(r0, r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r4 = 3048(0xbe8, float:4.271E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void p1(J4.InterfaceC1449q r3, int r4, int r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 0
                    r4 = 1
                    r5 = 3052(0xbec, float:4.277E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void p3(J4.InterfaceC1449q r3, int r4, int r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 0
                    r4 = 1
                    r5 = 3053(0xbed, float:4.278E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void q1(J4.InterfaceC1449q r3, int r4, int r5, android.os.IBinder r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongBinder(r6)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 1
                    r4 = 3032(0xbd8, float:4.249E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void s3(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3058(0xbf2, float:4.285E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void t1(J4.InterfaceC1449q r3, int r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 3005(0xbbd, float:4.211E-42)
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void t2(J4.InterfaceC1449q r3, int r4, long r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeLong(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 0
                    r4 = 1
                    r5 = 3038(0xbde, float:4.257E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void u1(J4.InterfaceC1449q r3, int r4, android.os.Bundle r5, boolean r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    J4.r.b.b(r0, r5)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r6)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 3057(0xbf1, float:4.284E-42)
                    r4 = 0
                    r5 = 1
                    r2.transact(r3, r0, r4, r5)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void x2(J4.InterfaceC1449q r3, int r4, int r5, int r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r6)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L22
                    r3 = 0
                    r4 = 1
                    r5 = 3062(0xbf6, float:4.291E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void y0(J4.InterfaceC1449q r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L19
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L19
                    android.os.IBinder r3 = r3.f8977f     // Catch: java.lang.Throwable -> L19
                    r4 = 0
                    r1 = 1
                    r2 = 3045(0xbe5, float:4.267E-42)
                    r3.transact(r2, r0, r4, r1)     // Catch: java.lang.Throwable -> L19
                    r0.recycle()
                    return
                L19:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }

            @Override // J4.r
            public final void y2(J4.InterfaceC1449q r3, int r4, float r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeFloat(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 0
                    r4 = 1
                    r5 = 3002(0xbba, float:4.207E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.r
            public final void z2(J4.InterfaceC1449q r3, int r4, android.os.Bundle r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSession"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    J4.r.b.b(r0, r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8977f     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r4 = 3014(0xbc6, float:4.224E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }
        }

        @Override // android.os.IInterface
        public final android.os.IBinder asBinder() {
                r0 = this;
                return r0
        }

        @Override // android.os.Binder
        public final boolean onTransact(int r10, android.os.Parcel r11, android.os.Parcel r12, int r13) throws android.os.RemoteException {
                r9 = this;
                java.lang.String r0 = "androidx.media3.session.IMediaSession"
                r1 = 1
                if (r10 < r1) goto Ld
                r2 = 16777215(0xffffff, float:2.3509886E-38)
                if (r10 > r2) goto Ld
                r11.enforceInterface(r0)
            Ld:
                r2 = 1598968902(0x5f4e5446, float:1.4867585E19)
                if (r10 != r2) goto L16
                r12.writeString(r0)
                return r1
            L16:
                java.lang.String r2 = "Ignoring malformed Bundle for Rating"
                r0 = 0
                switch(r10) {
                    case 3002: goto L877;
                    case 3003: goto L861;
                    case 3004: goto L84f;
                    case 3005: goto L83d;
                    case 3006: goto L824;
                    case 3007: goto L80a;
                    case 3008: goto L7ea;
                    case 3009: goto L7c9;
                    case 3010: goto L7b3;
                    case 3011: goto L796;
                    case 3012: goto L777;
                    case 3013: goto L75e;
                    case 3014: goto L744;
                    case 3015: goto L72a;
                    case 3016: goto L706;
                    case 3017: goto L6f0;
                    case 3018: goto L6d7;
                    case 3019: goto L6c1;
                    case 3020: goto L6a7;
                    case 3021: goto L695;
                    case 3022: goto L67b;
                    case 3023: goto L65c;
                    case 3024: goto L64a;
                    case 3025: goto L638;
                    case 3026: goto L626;
                    case 3027: goto L60c;
                    case 3028: goto L5f6;
                    case 3029: goto L5a4;
                    case 3030: goto L586;
                    case 3031: goto L570;
                    case 3032: goto L556;
                    case 3033: goto L53c;
                    case 3034: goto L52a;
                    case 3035: goto L518;
                    case 3036: goto L506;
                    case 3037: goto L4f0;
                    case 3038: goto L4da;
                    case 3039: goto L4bf;
                    case 3040: goto L4ad;
                    case 3041: goto L49b;
                    case 3042: goto L489;
                    case 3043: goto L477;
                    case 3044: goto L45d;
                    case 3045: goto L44f;
                    case 3046: goto L43d;
                    case 3047: goto L42b;
                    case 3048: goto L411;
                    case 3049: goto L3c2;
                    case 3050: goto L385;
                    case 3051: goto L36b;
                    case 3052: goto L355;
                    case 3053: goto L33f;
                    case 3054: goto L322;
                    case 3055: goto L304;
                    case 3056: goto L2e5;
                    case 3057: goto L2c4;
                    case 3058: goto L2b2;
                    case 3059: goto L2a0;
                    case 3060: goto L274;
                    case 3061: goto L250;
                    case 3062: goto L236;
                    default: goto L1c;
                }
            L1c:
                java.lang.String r2 = "Ignoring malformed Bundle for LibraryParams"
                r0 = 0
                switch(r10) {
                    case 4001: goto L1fa;
                    case 4002: goto L1c5;
                    case 4003: goto L15e;
                    case 4004: goto L111;
                    case 4005: goto Laa;
                    case 4006: goto L5d;
                    case 4007: goto L27;
                    default: goto L22;
                }
            L22:
                boolean r9 = super.onTransact(r10, r11, r12, r13)
                return r9
            L27:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r3 = J4.InterfaceC1449q.a.s(r10)
                int r4 = r11.readInt()
                java.lang.String r10 = r11.readString()
                r2 = r9
                J4.i4 r2 = (J4.i4) r2
                if (r3 != 0) goto L3e
                goto L5f5
            L3e:
                boolean r9 = android.text.TextUtils.isEmpty(r10)
                if (r9 == 0) goto L4a
                java.lang.String r9 = "unsubscribe(): Ignoring empty parentId"
                C3.C1005x.g(r9)
                return r1
            L4a:
                J4.o3 r9 = new J4.o3
                r11 = 0
                r9.<init>(r10, r11)
                J4.H0 r7 = new J4.H0
                r7.<init>(r9)
                r5 = 0
                r6 = 50002(0xc352, float:7.0068E-41)
                r2.A(r3, r4, r5, r6, r7)
                return r1
            L5d:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r4 = J4.InterfaceC1449q.a.s(r10)
                int r5 = r11.readInt()
                java.lang.String r10 = r11.readString()
                android.os.Parcelable$Creator r12 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r12)
                android.os.Bundle r11 = (android.os.Bundle) r11
                r3 = r9
                J4.i4 r3 = (J4.i4) r3
                if (r4 != 0) goto L7c
                goto L5f5
            L7c:
                boolean r9 = android.text.TextUtils.isEmpty(r10)
                if (r9 == 0) goto L89
                java.lang.String r9 = "subscribe(): Ignoring empty parentId"
                C3.C1005x.g(r9)
                goto L5f5
            L89:
                if (r11 != 0) goto L8c
                goto L90
            L8c:
                J4.A1$a r0 = J4.A1.a.a(r11)     // Catch: java.lang.RuntimeException -> La3
            L90:
                J3.d r9 = new J3.d
                r9.<init>(r10, r0)
                J4.H0 r8 = new J4.H0
                r8.<init>(r9)
                r6 = 0
                r7 = 50001(0xc351, float:7.0066E-41)
                r3.A(r4, r5, r6, r7, r8)
                goto L5f5
            La3:
                r0 = move-exception
                r9 = r0
                C3.C1005x.h(r2, r9)
                goto L5f5
            Laa:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r4 = J4.InterfaceC1449q.a.s(r10)
                int r5 = r11.readInt()
                java.lang.String r10 = r11.readString()
                int r12 = r11.readInt()
                int r13 = r11.readInt()
                android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r3)
                android.os.Bundle r11 = (android.os.Bundle) r11
                r3 = r9
                J4.i4 r3 = (J4.i4) r3
                if (r4 != 0) goto Ld1
                goto L5f5
            Ld1:
                boolean r9 = android.text.TextUtils.isEmpty(r10)
                if (r9 == 0) goto Lde
                java.lang.String r9 = "getSearchResult(): Ignoring empty query"
                C3.C1005x.g(r9)
                goto L5f5
            Lde:
                if (r12 >= 0) goto Le7
                java.lang.String r9 = "getSearchResult(): Ignoring negative page"
                C3.C1005x.g(r9)
                goto L5f5
            Le7:
                if (r13 >= r1) goto Lf0
                java.lang.String r9 = "getSearchResult(): Ignoring pageSize less than 1"
                C3.C1005x.g(r9)
                goto L5f5
            Lf0:
                if (r11 != 0) goto Lf3
                goto Lf7
            Lf3:
                J4.A1$a r0 = J4.A1.a.a(r11)     // Catch: java.lang.RuntimeException -> L10a
            Lf7:
                I3.H r9 = new I3.H
                r9.<init>(r12, r13, r0, r10)
                J4.H0 r8 = new J4.H0
                r8.<init>(r9)
                r6 = 0
                r7 = 50006(0xc356, float:7.0073E-41)
                r3.A(r4, r5, r6, r7, r8)
                goto L5f5
            L10a:
                r0 = move-exception
                r9 = r0
                C3.C1005x.h(r2, r9)
                goto L5f5
            L111:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r4 = J4.InterfaceC1449q.a.s(r10)
                int r5 = r11.readInt()
                java.lang.String r10 = r11.readString()
                android.os.Parcelable$Creator r12 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r12)
                android.os.Bundle r11 = (android.os.Bundle) r11
                r3 = r9
                J4.i4 r3 = (J4.i4) r3
                if (r4 != 0) goto L130
                goto L5f5
            L130:
                boolean r9 = android.text.TextUtils.isEmpty(r10)
                if (r9 == 0) goto L13d
                java.lang.String r9 = "search(): Ignoring empty query"
                C3.C1005x.g(r9)
                goto L5f5
            L13d:
                if (r11 != 0) goto L140
                goto L144
            L140:
                J4.A1$a r0 = J4.A1.a.a(r11)     // Catch: java.lang.RuntimeException -> L157
            L144:
                D9.m r9 = new D9.m
                r9.<init>(r10, r0)
                J4.H0 r8 = new J4.H0
                r8.<init>(r9)
                r6 = 0
                r7 = 50005(0xc355, float:7.0072E-41)
                r3.A(r4, r5, r6, r7, r8)
                goto L5f5
            L157:
                r0 = move-exception
                r9 = r0
                C3.C1005x.h(r2, r9)
                goto L5f5
            L15e:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r4 = J4.InterfaceC1449q.a.s(r10)
                int r5 = r11.readInt()
                java.lang.String r10 = r11.readString()
                int r12 = r11.readInt()
                int r13 = r11.readInt()
                android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r3)
                android.os.Bundle r11 = (android.os.Bundle) r11
                r3 = r9
                J4.i4 r3 = (J4.i4) r3
                if (r4 != 0) goto L185
                goto L5f5
            L185:
                boolean r9 = android.text.TextUtils.isEmpty(r10)
                if (r9 == 0) goto L192
                java.lang.String r9 = "getChildren(): Ignoring empty parentId"
                C3.C1005x.g(r9)
                goto L5f5
            L192:
                if (r12 >= 0) goto L19b
                java.lang.String r9 = "getChildren(): Ignoring negative page"
                C3.C1005x.g(r9)
                goto L5f5
            L19b:
                if (r13 >= r1) goto L1a4
                java.lang.String r9 = "getChildren(): Ignoring pageSize less than 1"
                C3.C1005x.g(r9)
                goto L5f5
            L1a4:
                if (r11 != 0) goto L1a7
                goto L1ab
            L1a7:
                J4.A1$a r0 = J4.A1.a.a(r11)     // Catch: java.lang.RuntimeException -> L1be
            L1ab:
                J4.p3 r9 = new J4.p3
                r9.<init>(r12, r13, r0, r10)
                J4.H0 r8 = new J4.H0
                r8.<init>(r9)
                r6 = 0
                r7 = 50003(0xc353, float:7.0069E-41)
                r3.A(r4, r5, r6, r7, r8)
                goto L5f5
            L1be:
                r0 = move-exception
                r9 = r0
                C3.C1005x.h(r2, r9)
                goto L5f5
            L1c5:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r3 = J4.InterfaceC1449q.a.s(r10)
                int r4 = r11.readInt()
                java.lang.String r10 = r11.readString()
                r2 = r9
                J4.i4 r2 = (J4.i4) r2
                if (r3 != 0) goto L1dc
                goto L5f5
            L1dc:
                boolean r9 = android.text.TextUtils.isEmpty(r10)
                if (r9 == 0) goto L1e8
                java.lang.String r9 = "getItem(): Ignoring empty mediaId"
                C3.C1005x.g(r9)
                return r1
            L1e8:
                J4.P2 r9 = new J4.P2
                r9.<init>(r10)
                J4.H0 r7 = new J4.H0
                r7.<init>(r9)
                r5 = 0
                r6 = 50004(0xc354, float:7.007E-41)
                r2.A(r3, r4, r5, r6, r7)
                return r1
            L1fa:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r4 = J4.InterfaceC1449q.a.s(r10)
                int r5 = r11.readInt()
                android.os.Parcelable$Creator r10 = android.os.Bundle.CREATOR
                java.lang.Object r10 = J4.r.b.a(r11, r10)
                android.os.Bundle r10 = (android.os.Bundle) r10
                r3 = r9
                J4.i4 r3 = (J4.i4) r3
                if (r4 != 0) goto L215
                goto L5f5
            L215:
                if (r10 != 0) goto L218
                goto L21c
            L218:
                J4.A1$a r0 = J4.A1.a.a(r10)     // Catch: java.lang.RuntimeException -> L22f
            L21c:
                I3.M r9 = new I3.M
                r9.<init>(r0)
                J4.H0 r8 = new J4.H0
                r8.<init>(r9)
                r6 = 0
                r7 = 50000(0xc350, float:7.0065E-41)
                r3.A(r4, r5, r6, r7, r8)
                goto L5f5
            L22f:
                r0 = move-exception
                r9 = r0
                C3.C1005x.h(r2, r9)
                goto L5f5
            L236:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r13 = r11.readInt()
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.x2(r10, r12, r13, r11)
                return r1
            L250:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r3 = J4.InterfaceC1449q.a.s(r10)
                int r4 = r11.readInt()
                android.os.Parcelable$Creator r10 = android.view.Surface.CREATOR
                java.lang.Object r10 = J4.r.b.a(r11, r10)
                r5 = r10
                android.view.Surface r5 = (android.view.Surface) r5
                int r6 = r11.readInt()
                int r7 = r11.readInt()
                r2 = r9
                J4.i4 r2 = (J4.i4) r2
                r2.L(r3, r4, r5, r6, r7)
                return r1
            L274:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r3 = J4.InterfaceC1449q.a.s(r10)
                int r4 = r11.readInt()
                android.os.Parcelable$Creator r10 = android.os.Bundle.CREATOR
                java.lang.Object r12 = J4.r.b.a(r11, r10)
                r5 = r12
                android.os.Bundle r5 = (android.os.Bundle) r5
                java.lang.Object r10 = J4.r.b.a(r11, r10)
                r6 = r10
                android.os.Bundle r6 = (android.os.Bundle) r6
                int r10 = r11.readInt()
                if (r10 == 0) goto L298
                r7 = r1
                goto L299
            L298:
                r7 = r0
            L299:
                r2 = r9
                J4.i4 r2 = (J4.i4) r2
                r2.K1(r3, r4, r5, r6, r7)
                return r1
            L2a0:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.b3(r10, r11)
                return r1
            L2b2:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.s3(r10, r11)
                return r1
            L2c4:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.Parcelable$Creator r13 = android.os.Bundle.CREATOR
                java.lang.Object r13 = J4.r.b.a(r11, r13)
                android.os.Bundle r13 = (android.os.Bundle) r13
                int r11 = r11.readInt()
                if (r11 == 0) goto L2df
                r0 = r1
            L2df:
                J4.i4 r9 = (J4.i4) r9
                r9.u1(r10, r12, r13, r0)
                return r1
            L2e5:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r3 = J4.InterfaceC1449q.a.s(r10)
                int r4 = r11.readInt()
                int r5 = r11.readInt()
                int r6 = r11.readInt()
                android.os.IBinder r7 = r11.readStrongBinder()
                r2 = r9
                J4.i4 r2 = (J4.i4) r2
                r2.J1(r3, r4, r5, r6, r7)
                return r1
            L304:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r13 = r11.readInt()
                android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r0)
                android.os.Bundle r11 = (android.os.Bundle) r11
                J4.i4 r9 = (J4.i4) r9
                r9.T2(r10, r12, r13, r11)
                return r1
            L322:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r13 = r11.readInt()
                if (r13 == 0) goto L335
                r0 = r1
            L335:
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.A2(r10, r12, r0, r11)
                return r1
            L33f:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.p3(r10, r12, r11)
                return r1
            L355:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.p1(r10, r12, r11)
                return r1
            L36b:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r13 = r11.readInt()
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.S(r10, r12, r13, r11)
                return r1
            L385:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r4 = J4.InterfaceC1449q.a.s(r10)
                int r5 = r11.readInt()
                android.os.Parcelable$Creator r10 = android.os.Bundle.CREATOR
                java.lang.Object r10 = J4.r.b.a(r11, r10)
                android.os.Bundle r10 = (android.os.Bundle) r10
                r3 = r9
                J4.i4 r3 = (J4.i4) r3
                if (r4 == 0) goto L5f5
                if (r10 != 0) goto L3a2
                goto L5f5
            L3a2:
                z3.G r9 = p509z3.G.a(r10)     // Catch: java.lang.RuntimeException -> L3bb
                J4.N0 r10 = new J4.N0
                r11 = 3
                r10.<init>(r9, r11)
                Fd.b r8 = new Fd.b
                r9 = 4
                r8.<init>(r10, r9)
                r6 = 0
                r7 = 40010(0x9c4a, float:5.6066E-41)
                r3.A(r4, r5, r6, r7, r8)
                goto L5f5
            L3bb:
                r0 = move-exception
                r9 = r0
                C3.C1005x.h(r2, r9)
                goto L5f5
            L3c2:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r4 = J4.InterfaceC1449q.a.s(r10)
                int r5 = r11.readInt()
                java.lang.String r10 = r11.readString()
                android.os.Parcelable$Creator r12 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r12)
                android.os.Bundle r11 = (android.os.Bundle) r11
                r3 = r9
                J4.i4 r3 = (J4.i4) r3
                if (r4 == 0) goto L5f5
                if (r10 == 0) goto L5f5
                if (r11 != 0) goto L3e5
                goto L5f5
            L3e5:
                boolean r9 = android.text.TextUtils.isEmpty(r10)
                if (r9 == 0) goto L3f2
                java.lang.String r9 = "setRatingWithMediaId(): Ignoring empty mediaId"
                C3.C1005x.g(r9)
                goto L5f5
            L3f2:
                z3.G r9 = p509z3.G.a(r11)     // Catch: java.lang.RuntimeException -> L40a
                J4.I3 r11 = new J4.I3
                r11.<init>(r10, r9)
                Fd.b r8 = new Fd.b
                r9 = 4
                r8.<init>(r11, r9)
                r6 = 0
                r7 = 40010(0x9c4a, float:5.6066E-41)
                r3.A(r4, r5, r6, r7, r8)
                goto L5f5
            L40a:
                r0 = move-exception
                r9 = r0
                C3.C1005x.h(r2, r9)
                goto L5f5
            L411:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.Parcelable$Creator r13 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r13)
                android.os.Bundle r11 = (android.os.Bundle) r11
                J4.i4 r9 = (J4.i4) r9
                r9.p0(r10, r12, r11)
                return r1
            L42b:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.L3(r10, r11)
                return r1
            L43d:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.e3(r10, r11)
                return r1
            L44f:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                J4.i4 r9 = (J4.i4) r9
                r9.y0(r10)
                return r1
            L45d:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.Parcelable$Creator r13 = android.view.Surface.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r13)
                android.view.Surface r11 = (android.view.Surface) r11
                J4.i4 r9 = (J4.i4) r9
                r9.V(r10, r12, r11)
                return r1
            L477:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.X2(r10, r11)
                return r1
            L489:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.M(r10, r11)
                return r1
            L49b:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.U(r10, r11)
                return r1
            L4ad:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.F1(r10, r11)
                return r1
            L4bf:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r3 = J4.InterfaceC1449q.a.s(r10)
                int r4 = r11.readInt()
                int r5 = r11.readInt()
                long r6 = r11.readLong()
                r2 = r9
                J4.i4 r2 = (J4.i4) r2
                r2.H0(r3, r4, r5, r6)
                return r1
            L4da:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                long r2 = r11.readLong()
                J4.i4 r9 = (J4.i4) r9
                r9.t2(r10, r12, r2)
                return r1
            L4f0:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.O0(r10, r12, r11)
                return r1
            L506:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.f0(r10, r11)
                return r1
            L518:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.H(r10, r11)
                return r1
            L52a:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.f1(r10, r11)
                return r1
            L53c:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.Parcelable$Creator r13 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r13)
                android.os.Bundle r11 = (android.os.Bundle) r11
                J4.i4 r9 = (J4.i4) r9
                r9.i0(r10, r12, r11)
                return r1
            L556:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r13 = r11.readInt()
                android.os.IBinder r11 = r11.readStrongBinder()
                J4.i4 r9 = (J4.i4) r9
                r9.q1(r10, r12, r13, r11)
                return r1
            L570:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.IBinder r11 = r11.readStrongBinder()
                J4.i4 r9 = (J4.i4) r9
                r9.Y(r10, r12, r11)
                return r1
            L586:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r13 = r11.readInt()
                android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r0)
                android.os.Bundle r11 = (android.os.Bundle) r11
                J4.i4 r9 = (J4.i4) r9
                r9.B1(r10, r12, r13, r11)
                return r1
            L5a4:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.Parcelable$Creator r13 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r13)
                android.os.Bundle r11 = (android.os.Bundle) r11
                J4.i4 r9 = (J4.i4) r9
                if (r10 == 0) goto L5f5
                if (r11 != 0) goto L5bf
                goto L5f5
            L5bf:
                J4.k<android.os.IBinder> r13 = r9.f8626h
                android.os.IBinder r10 = r10.asBinder()
                J4.q2$e r10 = r13.g(r10)
                if (r10 != 0) goto L5cc
                goto L5f5
            L5cc:
                int r13 = r10.f8959c     // Catch: java.lang.RuntimeException -> L5ee
                z3.w r11 = p509z3.C7059w.b(r13, r11)     // Catch: java.lang.RuntimeException -> L5ee
                I3.G r13 = new I3.G
                r0 = 3
                r13.<init>(r11, r0)
                J3.C r11 = new J3.C
                r11.<init>()
                J4.X3 r0 = new J4.X3
                r0.<init>(r13, r11)
                Fd.b r11 = new Fd.b
                r13 = 4
                r11.<init>(r0, r13)
                r13 = 20
                r9.P3(r10, r12, r13, r11)
                goto L5f5
            L5ee:
                r0 = move-exception
                r9 = r0
                java.lang.String r10 = "Ignoring malformed Bundle for MediaItem"
                C3.C1005x.h(r10, r9)
            L5f5:
                return r1
            L5f6:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                float r11 = r11.readFloat()
                J4.i4 r9 = (J4.i4) r9
                r9.g3(r10, r12, r11)
                return r1
            L60c:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.Parcelable$Creator r13 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r13)
                android.os.Bundle r11 = (android.os.Bundle) r11
                J4.i4 r9 = (J4.i4) r9
                r9.O(r10, r12, r11)
                return r1
            L626:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.G2(r10, r11)
                return r1
            L638:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.j0(r10, r11)
                return r1
            L64a:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.d1(r10, r11)
                return r1
            L65c:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r3 = J4.InterfaceC1449q.a.s(r10)
                int r4 = r11.readInt()
                int r5 = r11.readInt()
                int r6 = r11.readInt()
                int r7 = r11.readInt()
                r2 = r9
                J4.i4 r2 = (J4.i4) r2
                r2.U2(r3, r4, r5, r6, r7)
                return r1
            L67b:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r13 = r11.readInt()
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.N2(r10, r12, r13, r11)
                return r1
            L695:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.e0(r10, r11)
                return r1
            L6a7:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r13 = r11.readInt()
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.H1(r10, r12, r13, r11)
                return r1
            L6c1:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.F(r10, r12, r11)
                return r1
            L6d7:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r11 = r11.readInt()
                if (r11 == 0) goto L6ea
                r0 = r1
            L6ea:
                J4.i4 r9 = (J4.i4) r9
                r9.k2(r10, r12, r0)
                return r1
            L6f0:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.X(r10, r12, r11)
                return r1
            L706:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r3 = J4.InterfaceC1449q.a.s(r10)
                int r4 = r11.readInt()
                android.os.Parcelable$Creator r10 = android.os.Bundle.CREATOR
                java.lang.Object r12 = J4.r.b.a(r11, r10)
                r5 = r12
                android.os.Bundle r5 = (android.os.Bundle) r5
                java.lang.Object r10 = J4.r.b.a(r11, r10)
                r6 = r10
                android.os.Bundle r6 = (android.os.Bundle) r6
                r2 = r9
                J4.i4 r2 = (J4.i4) r2
                r7 = 0
                r2.K1(r3, r4, r5, r6, r7)
                return r1
            L72a:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.Parcelable$Creator r13 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r13)
                android.os.Bundle r11 = (android.os.Bundle) r11
                J4.i4 r9 = (J4.i4) r9
                r9.c1(r10, r12, r11)
                return r1
            L744:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.Parcelable$Creator r13 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r13)
                android.os.Bundle r11 = (android.os.Bundle) r11
                J4.i4 r9 = (J4.i4) r9
                r9.z2(r10, r12, r11)
                return r1
            L75e:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r11 = r11.readInt()
                if (r11 == 0) goto L771
                r0 = r1
            L771:
                J4.i4 r9 = (J4.i4) r9
                r9.I2(r10, r12, r0)
                return r1
            L777:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r3 = J4.InterfaceC1449q.a.s(r10)
                int r4 = r11.readInt()
                android.os.IBinder r5 = r11.readStrongBinder()
                int r6 = r11.readInt()
                long r7 = r11.readLong()
                r2 = r9
                J4.i4 r2 = (J4.i4) r2
                r2.l2(r3, r4, r5, r6, r7)
                return r1
            L796:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.IBinder r13 = r11.readStrongBinder()
                int r11 = r11.readInt()
                if (r11 == 0) goto L7ad
                r0 = r1
            L7ad:
                J4.i4 r9 = (J4.i4) r9
                r9.I1(r10, r12, r13, r0)
                return r1
            L7b3:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.IBinder r11 = r11.readStrongBinder()
                J4.i4 r9 = (J4.i4) r9
                r9.I1(r10, r12, r11, r1)
                return r1
            L7c9:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.Parcelable$Creator r13 = android.os.Bundle.CREATOR
                java.lang.Object r13 = J4.r.b.a(r11, r13)
                android.os.Bundle r13 = (android.os.Bundle) r13
                int r11 = r11.readInt()
                if (r11 == 0) goto L7e4
                r0 = r1
            L7e4:
                J4.i4 r9 = (J4.i4) r9
                r9.f3(r10, r12, r13, r0)
                return r1
            L7ea:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r3 = J4.InterfaceC1449q.a.s(r10)
                int r4 = r11.readInt()
                android.os.Parcelable$Creator r10 = android.os.Bundle.CREATOR
                java.lang.Object r10 = J4.r.b.a(r11, r10)
                r5 = r10
                android.os.Bundle r5 = (android.os.Bundle) r5
                long r6 = r11.readLong()
                r2 = r9
                J4.i4 r2 = (J4.i4) r2
                r2.B2(r3, r4, r5, r6)
                return r1
            L80a:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                android.os.Parcelable$Creator r13 = android.os.Bundle.CREATOR
                java.lang.Object r11 = J4.r.b.a(r11, r13)
                android.os.Bundle r11 = (android.os.Bundle) r11
                J4.i4 r9 = (J4.i4) r9
                r9.f3(r10, r12, r11, r1)
                return r1
            L824:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r11 = r11.readInt()
                if (r11 == 0) goto L837
                r0 = r1
            L837:
                J4.i4 r9 = (J4.i4) r9
                r9.a0(r10, r12, r0)
                return r1
            L83d:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.t1(r10, r11)
                return r1
            L84f:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.B3(r10, r11)
                return r1
            L861:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                int r11 = r11.readInt()
                J4.i4 r9 = (J4.i4) r9
                r9.b1(r10, r12, r11)
                return r1
            L877:
                android.os.IBinder r10 = r11.readStrongBinder()
                J4.q r10 = J4.InterfaceC1449q.a.s(r10)
                int r12 = r11.readInt()
                float r11 = r11.readFloat()
                J4.i4 r9 = (J4.i4) r9
                r9.y2(r10, r12, r11)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static java.lang.Object a(android.os.Parcel r1, android.os.Parcelable.Creator r2) {
                int r0 = r1.readInt()
                if (r0 == 0) goto Lb
                java.lang.Object r1 = r2.createFromParcel(r1)
                return r1
            Lb:
                r1 = 0
                return r1
        }

        public static void b(android.os.Parcel r2, android.os.Parcelable r3) {
                r0 = 0
                if (r3 == 0) goto Lb
                r1 = 1
                r2.writeInt(r1)
                r3.writeToParcel(r2, r0)
                return
            Lb:
                r2.writeInt(r0)
                return
        }
    }

    void A2(J4.InterfaceC1449q r1, int r2, boolean r3, int r4) throws android.os.RemoteException;

    void B1(J4.InterfaceC1449q r1, int r2, int r3, android.os.Bundle r4) throws android.os.RemoteException;

    void B2(J4.InterfaceC1449q r1, int r2, android.os.Bundle r3, long r4) throws android.os.RemoteException;

    void B3(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void F(J4.InterfaceC1449q r1, int r2, int r3) throws android.os.RemoteException;

    void F1(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void G2(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void H(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void H0(J4.InterfaceC1449q r1, int r2, int r3, long r4) throws android.os.RemoteException;

    void H1(J4.InterfaceC1449q r1, int r2, int r3, int r4) throws android.os.RemoteException;

    void I1(J4.InterfaceC1449q r1, int r2, android.os.IBinder r3, boolean r4) throws android.os.RemoteException;

    void I2(J4.InterfaceC1449q r1, int r2, boolean r3) throws android.os.RemoteException;

    void J1(J4.InterfaceC1449q r1, int r2, int r3, int r4, android.os.IBinder r5) throws android.os.RemoteException;

    void K1(J4.InterfaceC1449q r1, int r2, android.os.Bundle r3, android.os.Bundle r4, boolean r5) throws android.os.RemoteException;

    void L(J4.InterfaceC1449q r1, int r2, android.view.Surface r3, int r4, int r5) throws android.os.RemoteException;

    void L3(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void M(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void N2(J4.InterfaceC1449q r1, int r2, int r3, int r4) throws android.os.RemoteException;

    void O(J4.InterfaceC1449q r1, int r2, android.os.Bundle r3) throws android.os.RemoteException;

    void O0(J4.InterfaceC1449q r1, int r2, int r3) throws android.os.RemoteException;

    void P0(J4.InterfaceC1449q r1, int r2, android.os.Bundle r3, android.os.Bundle r4) throws android.os.RemoteException;

    void S(J4.InterfaceC1449q r1, int r2, int r3, int r4) throws android.os.RemoteException;

    void T2(J4.InterfaceC1449q r1, int r2, int r3, android.os.Bundle r4) throws android.os.RemoteException;

    void U(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void U2(J4.InterfaceC1449q r1, int r2, int r3, int r4, int r5) throws android.os.RemoteException;

    void V(J4.InterfaceC1449q r1, int r2, android.view.Surface r3) throws android.os.RemoteException;

    void X(J4.InterfaceC1449q r1, int r2, int r3) throws android.os.RemoteException;

    void X2(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void Y(J4.InterfaceC1449q r1, int r2, android.os.IBinder r3) throws android.os.RemoteException;

    void a0(J4.InterfaceC1449q r1, int r2, boolean r3) throws android.os.RemoteException;

    void b1(J4.InterfaceC1449q r1, int r2, int r3) throws android.os.RemoteException;

    void b3(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void c1(J4.InterfaceC1449q r1, int r2, android.os.Bundle r3) throws android.os.RemoteException;

    void d1(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void e0(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void e1(J4.InterfaceC1449q r1, int r2, android.os.Bundle r3) throws android.os.RemoteException;

    void e3(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void f0(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void f1(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void f3(J4.InterfaceC1449q r1, int r2, android.os.Bundle r3, boolean r4) throws android.os.RemoteException;

    void g3(J4.InterfaceC1449q r1, int r2, float r3) throws android.os.RemoteException;

    void i0(J4.InterfaceC1449q r1, int r2, android.os.Bundle r3) throws android.os.RemoteException;

    void j0(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void k2(J4.InterfaceC1449q r1, int r2, boolean r3) throws android.os.RemoteException;

    void l2(J4.InterfaceC1449q r1, int r2, android.os.IBinder r3, int r4, long r5) throws android.os.RemoteException;

    void p0(J4.InterfaceC1449q r1, int r2, android.os.Bundle r3) throws android.os.RemoteException;

    void p1(J4.InterfaceC1449q r1, int r2, int r3) throws android.os.RemoteException;

    void p3(J4.InterfaceC1449q r1, int r2, int r3) throws android.os.RemoteException;

    void q1(J4.InterfaceC1449q r1, int r2, int r3, android.os.IBinder r4) throws android.os.RemoteException;

    void s3(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void t1(J4.InterfaceC1449q r1, int r2) throws android.os.RemoteException;

    void t2(J4.InterfaceC1449q r1, int r2, long r3) throws android.os.RemoteException;

    void u1(J4.InterfaceC1449q r1, int r2, android.os.Bundle r3, boolean r4) throws android.os.RemoteException;

    void x2(J4.InterfaceC1449q r1, int r2, int r3, int r4) throws android.os.RemoteException;

    void y0(J4.InterfaceC1449q r1) throws android.os.RemoteException;

    void y2(J4.InterfaceC1449q r1, int r2, float r3) throws android.os.RemoteException;

    void z2(J4.InterfaceC1449q r1, int r2, android.os.Bundle r3) throws android.os.RemoteException;
}
