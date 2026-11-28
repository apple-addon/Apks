package K4;

/* JADX INFO: renamed from: K4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1622b extends android.os.IInterface {

    /* JADX INFO: renamed from: K4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends android.os.Binder implements K4.InterfaceC1622b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f10535f = 0;

        /* JADX INFO: renamed from: K4.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0090a implements K4.InterfaceC1622b {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public android.os.IBinder f10536f;

            @Override // K4.InterfaceC1622b
            public final void O1(K4.InterfaceC1621a r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L28
                    K4.a$a r4 = (K4.InterfaceC1621a.AbstractBinderC0088a) r4     // Catch: java.lang.Throwable -> L28
                    r0.writeStrongBinder(r4)     // Catch: java.lang.Throwable -> L28
                    android.os.IBinder r3 = r3.f10536f     // Catch: java.lang.Throwable -> L28
                    r4 = 3
                    r2 = 0
                    boolean r3 = r3.transact(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> L28
                    if (r3 != 0) goto L1e
                    int r3 = K4.InterfaceC1622b.a.f10535f     // Catch: java.lang.Throwable -> L28
                L1e:
                    r1.readException()     // Catch: java.lang.Throwable -> L28
                    r1.recycle()
                    r0.recycle()
                    return
                L28:
                    r3 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r3
            }

            @Override // android.os.IInterface
            public final android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.f10536f
                    return r0
            }

            @Override // K4.InterfaceC1622b
            public final K4.C getPlaybackState() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L2c
                    android.os.IBinder r4 = r4.f10536f     // Catch: java.lang.Throwable -> L2c
                    r2 = 28
                    r3 = 0
                    boolean r4 = r4.transact(r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L2c
                    if (r4 != 0) goto L1a
                    int r4 = K4.InterfaceC1622b.a.f10535f     // Catch: java.lang.Throwable -> L2c
                L1a:
                    r1.readException()     // Catch: java.lang.Throwable -> L2c
                    int r4 = r1.readInt()     // Catch: java.lang.Throwable -> L2c
                    if (r4 == 0) goto L2e
                    android.os.Parcelable$Creator<K4.C> r4 = K4.C.CREATOR     // Catch: java.lang.Throwable -> L2c
                    java.lang.Object r4 = r4.createFromParcel(r1)     // Catch: java.lang.Throwable -> L2c
                    K4.C r4 = (K4.C) r4     // Catch: java.lang.Throwable -> L2c
                    goto L2f
                L2c:
                    r4 = move-exception
                    goto L36
                L2e:
                    r4 = 0
                L2f:
                    r1.recycle()
                    r0.recycle()
                    return r4
                L36:
                    r1.recycle()
                    r0.recycle()
                    throw r4
            }

            @Override // K4.InterfaceC1622b
            public final int getRepeatMode() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L28
                    android.os.IBinder r4 = r4.f10536f     // Catch: java.lang.Throwable -> L28
                    r2 = 37
                    r3 = 0
                    boolean r4 = r4.transact(r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L28
                    if (r4 != 0) goto L1a
                    int r4 = K4.InterfaceC1622b.a.f10535f     // Catch: java.lang.Throwable -> L28
                L1a:
                    r1.readException()     // Catch: java.lang.Throwable -> L28
                    int r4 = r1.readInt()     // Catch: java.lang.Throwable -> L28
                    r1.recycle()
                    r0.recycle()
                    return r4
                L28:
                    r4 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r4
            }

            @Override // K4.InterfaceC1622b
            public final int getShuffleMode() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L28
                    android.os.IBinder r4 = r4.f10536f     // Catch: java.lang.Throwable -> L28
                    r2 = 47
                    r3 = 0
                    boolean r4 = r4.transact(r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L28
                    if (r4 != 0) goto L1a
                    int r4 = K4.InterfaceC1622b.a.f10535f     // Catch: java.lang.Throwable -> L28
                L1a:
                    r1.readException()     // Catch: java.lang.Throwable -> L28
                    int r4 = r1.readInt()     // Catch: java.lang.Throwable -> L28
                    r1.recycle()
                    r0.recycle()
                    return r4
                L28:
                    r4 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r4
            }

            @Override // K4.InterfaceC1622b
            public final void n1(K4.InterfaceC1621a r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L28
                    K4.a$a r4 = (K4.InterfaceC1621a.AbstractBinderC0088a) r4     // Catch: java.lang.Throwable -> L28
                    r0.writeStrongBinder(r4)     // Catch: java.lang.Throwable -> L28
                    android.os.IBinder r3 = r3.f10536f     // Catch: java.lang.Throwable -> L28
                    r4 = 4
                    r2 = 0
                    boolean r3 = r3.transact(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> L28
                    if (r3 != 0) goto L1e
                    int r3 = K4.InterfaceC1622b.a.f10535f     // Catch: java.lang.Throwable -> L28
                L1e:
                    r1.readException()     // Catch: java.lang.Throwable -> L28
                    r1.recycle()
                    r0.recycle()
                    return
                L28:
                    r3 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r3
            }

            @Override // K4.InterfaceC1622b
            public final boolean r() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L2b
                    android.os.IBinder r4 = r4.f10536f     // Catch: java.lang.Throwable -> L2b
                    r2 = 45
                    r3 = 0
                    boolean r4 = r4.transact(r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L2b
                    if (r4 != 0) goto L1a
                    int r4 = K4.InterfaceC1622b.a.f10535f     // Catch: java.lang.Throwable -> L2b
                L1a:
                    r1.readException()     // Catch: java.lang.Throwable -> L2b
                    int r4 = r1.readInt()     // Catch: java.lang.Throwable -> L2b
                    if (r4 == 0) goto L24
                    r3 = 1
                L24:
                    r1.recycle()
                    r0.recycle()
                    return r3
                L2b:
                    r4 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r4
            }
        }

        @Override // android.os.IInterface
        public final android.os.IBinder asBinder() {
                r0 = this;
                return r0
        }

        @Override // android.os.Binder
        public final boolean onTransact(int r6, android.os.Parcel r7, android.os.Parcel r8, int r9) throws android.os.RemoteException {
                r5 = this;
                java.lang.String r0 = "android.support.v4.media.session.IMediaControllerCallback"
                r1 = 0
                r2 = 3
                r3 = 1
                java.lang.String r4 = "android.support.v4.media.session.IMediaSession"
                if (r6 == r2) goto Ldc
                r2 = 4
                if (r6 == r2) goto Lb1
                r0 = 28
                r2 = 0
                if (r6 == r0) goto L95
                r0 = 37
                if (r6 == r0) goto L82
                r0 = 45
                if (r6 == r0) goto L70
                r0 = 47
                if (r6 == r0) goto L5d
                r0 = 50
                if (r6 == r0) goto L32
                r0 = 1598968902(0x5f4e5446, float:1.4867585E19)
                if (r6 == r0) goto L2b
                boolean r5 = super.onTransact(r6, r7, r8, r9)
                return r5
            L2b:
                r8.getClass()
                r8.writeString(r4)
                return r3
            L32:
                r7.enforceInterface(r4)
                K4.A$d$a r5 = (K4.A.d.a) r5
                java.lang.ref.WeakReference<K4.A$d> r5 = r5.f10490g
                java.lang.Object r5 = r5.get()
                K4.A$d r5 = (K4.A.d) r5
                if (r5 == 0) goto L4a
                android.os.Bundle r5 = r5.f10483e
                if (r5 == 0) goto L4a
                android.os.Bundle r1 = new android.os.Bundle
                r1.<init>(r5)
            L4a:
                r8.getClass()
                r8.writeNoException()
                if (r1 == 0) goto L59
                r8.writeInt(r3)
                r1.writeToParcel(r8, r3)
                return r3
            L59:
                r8.writeInt(r2)
                return r3
            L5d:
                r7.enforceInterface(r4)
                K4.A$d$a r5 = (K4.A.d.a) r5
                int r5 = r5.getShuffleMode()
                r8.getClass()
                r8.writeNoException()
                r8.writeInt(r5)
                return r3
            L70:
                r7.enforceInterface(r4)
                K4.A$d$a r5 = (K4.A.d.a) r5
                r5.r()
                r8.getClass()
                r8.writeNoException()
                r8.writeInt(r2)
                return r3
            L82:
                r7.enforceInterface(r4)
                K4.A$d$a r5 = (K4.A.d.a) r5
                int r5 = r5.getRepeatMode()
                r8.getClass()
                r8.writeNoException()
                r8.writeInt(r5)
                return r3
            L95:
                r7.enforceInterface(r4)
                K4.A$d$a r5 = (K4.A.d.a) r5
                K4.C r5 = r5.getPlaybackState()
                r8.getClass()
                r8.writeNoException()
                if (r5 == 0) goto Lad
                r8.writeInt(r3)
                r5.writeToParcel(r8, r3)
                return r3
            Lad:
                r8.writeInt(r2)
                return r3
            Lb1:
                r7.enforceInterface(r4)
                android.os.IBinder r6 = r7.readStrongBinder()
                if (r6 != 0) goto Lbb
                goto Ld0
            Lbb:
                android.os.IInterface r7 = r6.queryLocalInterface(r0)
                if (r7 == 0) goto Lc9
                boolean r9 = r7 instanceof K4.InterfaceC1621a
                if (r9 == 0) goto Lc9
                r1 = r7
                K4.a r1 = (K4.InterfaceC1621a) r1
                goto Ld0
            Lc9:
                K4.a$a$a r1 = new K4.a$a$a
                r1.<init>()
                r1.f10534f = r6
            Ld0:
                K4.A$d$a r5 = (K4.A.d.a) r5
                r5.n1(r1)
                r8.getClass()
                r8.writeNoException()
                return r3
            Ldc:
                r7.enforceInterface(r4)
                android.os.IBinder r6 = r7.readStrongBinder()
                if (r6 != 0) goto Le6
                goto Lfb
            Le6:
                android.os.IInterface r7 = r6.queryLocalInterface(r0)
                if (r7 == 0) goto Lf4
                boolean r9 = r7 instanceof K4.InterfaceC1621a
                if (r9 == 0) goto Lf4
                r1 = r7
                K4.a r1 = (K4.InterfaceC1621a) r1
                goto Lfb
            Lf4:
                K4.a$a$a r1 = new K4.a$a$a
                r1.<init>()
                r1.f10534f = r6
            Lfb:
                K4.A$d$a r5 = (K4.A.d.a) r5
                r5.O1(r1)
                r8.getClass()
                r8.writeNoException()
                return r3
        }
    }

    void O1(K4.InterfaceC1621a r1) throws android.os.RemoteException;

    K4.C getPlaybackState() throws android.os.RemoteException;

    int getRepeatMode() throws android.os.RemoteException;

    int getShuffleMode() throws android.os.RemoteException;

    void n1(K4.InterfaceC1621a r1) throws android.os.RemoteException;

    boolean r() throws android.os.RemoteException;
}
