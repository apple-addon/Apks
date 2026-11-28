package K4;

/* JADX INFO: renamed from: K4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1621a extends android.os.IInterface {

    /* JADX INFO: renamed from: K4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractBinderC0088a extends android.os.Binder implements K4.InterfaceC1621a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f10533f = 0;

        /* JADX INFO: renamed from: K4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0089a implements K4.InterfaceC1621a {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public android.os.IBinder f10534f;

            @Override // android.os.IInterface
            public final android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.f10534f
                    return r0
            }

            @Override // K4.InterfaceC1621a
            public final void l1(int r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "android.support.v4.media.session.IMediaControllerCallback"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1e
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1e
                    android.os.IBinder r3 = r3.f10534f     // Catch: java.lang.Throwable -> L1e
                    r4 = 0
                    r1 = 1
                    r2 = 12
                    boolean r3 = r3.transact(r2, r0, r4, r1)     // Catch: java.lang.Throwable -> L1e
                    if (r3 != 0) goto L1a
                    int r3 = K4.InterfaceC1621a.AbstractBinderC0088a.f10533f     // Catch: java.lang.Throwable -> L1e
                L1a:
                    r0.recycle()
                    return
                L1e:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }

            @Override // K4.InterfaceC1621a
            public final void n3(K4.C r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "android.support.v4.media.session.IMediaControllerCallback"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L21
                    r1 = 1
                    r0.writeInt(r1)     // Catch: java.lang.Throwable -> L21
                    r2 = 0
                    r4.writeToParcel(r0, r2)     // Catch: java.lang.Throwable -> L21
                    android.os.IBinder r3 = r3.f10534f     // Catch: java.lang.Throwable -> L21
                    r4 = 3
                    r2 = 0
                    boolean r3 = r3.transact(r4, r0, r2, r1)     // Catch: java.lang.Throwable -> L21
                    if (r3 != 0) goto L1d
                    int r3 = K4.InterfaceC1621a.AbstractBinderC0088a.f10533f     // Catch: java.lang.Throwable -> L21
                L1d:
                    r0.recycle()
                    return
                L21:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }

            @Override // K4.InterfaceC1621a
            public final void onRepeatModeChanged(int r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "android.support.v4.media.session.IMediaControllerCallback"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1e
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1e
                    android.os.IBinder r3 = r3.f10534f     // Catch: java.lang.Throwable -> L1e
                    r4 = 0
                    r1 = 1
                    r2 = 9
                    boolean r3 = r3.transact(r2, r0, r4, r1)     // Catch: java.lang.Throwable -> L1e
                    if (r3 != 0) goto L1a
                    int r3 = K4.InterfaceC1621a.AbstractBinderC0088a.f10533f     // Catch: java.lang.Throwable -> L1e
                L1a:
                    r0.recycle()
                    return
                L1e:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }
        }

        @Override // android.os.IInterface
        public final android.os.IBinder asBinder() {
                r0 = this;
                return r0
        }

        @Override // android.os.Binder
        public final boolean onTransact(int r5, android.os.Parcel r6, android.os.Parcel r7, int r8) throws android.os.RemoteException {
                r4 = this;
                r0 = 3
                r1 = 0
                r2 = 1
                java.lang.String r3 = "android.support.v4.media.session.IMediaControllerCallback"
                if (r5 == r0) goto L70
                r0 = 9
                if (r5 == r0) goto L63
                r0 = 1598968902(0x5f4e5446, float:1.4867585E19)
                if (r5 == r0) goto L5c
                switch(r5) {
                    case 11: goto L3a;
                    case 12: goto L2d;
                    case 13: goto L18;
                    default: goto L13;
                }
            L13:
                boolean r4 = super.onTransact(r5, r6, r7, r8)
                return r4
            L18:
                r6.enforceInterface(r3)
                K4.x$a$a r4 = (K4.x.a.BinderC0093a) r4
                java.lang.ref.WeakReference<K4.x$a> r4 = r4.f10655g
                java.lang.Object r4 = r4.get()
                K4.x$a r4 = (K4.x.a) r4
                if (r4 == 0) goto L5b
                r5 = 13
                r4.m(r5, r1)
                return r2
            L2d:
                r6.enforceInterface(r3)
                int r5 = r6.readInt()
                K4.x$a$a r4 = (K4.x.a.BinderC0093a) r4
                r4.l1(r5)
                return r2
            L3a:
                r6.enforceInterface(r3)
                int r5 = r6.readInt()
                if (r5 == 0) goto L45
                r5 = r2
                goto L46
            L45:
                r5 = 0
            L46:
                K4.x$a$a r4 = (K4.x.a.BinderC0093a) r4
                java.lang.ref.WeakReference<K4.x$a> r4 = r4.f10655g
                java.lang.Object r4 = r4.get()
                K4.x$a r4 = (K4.x.a) r4
                if (r4 == 0) goto L5b
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                r6 = 11
                r4.m(r6, r5)
            L5b:
                return r2
            L5c:
                r7.getClass()
                r7.writeString(r3)
                return r2
            L63:
                r6.enforceInterface(r3)
                int r5 = r6.readInt()
                K4.x$a$a r4 = (K4.x.a.BinderC0093a) r4
                r4.onRepeatModeChanged(r5)
                return r2
            L70:
                r6.enforceInterface(r3)
                int r5 = r6.readInt()
                if (r5 == 0) goto L82
                android.os.Parcelable$Creator<K4.C> r5 = K4.C.CREATOR
                java.lang.Object r5 = r5.createFromParcel(r6)
                r1 = r5
                K4.C r1 = (K4.C) r1
            L82:
                K4.x$a$a r4 = (K4.x.a.BinderC0093a) r4
                r4.n3(r1)
                return r2
        }
    }

    void l1(int r1) throws android.os.RemoteException;

    void n3(K4.C r1) throws android.os.RemoteException;

    void onRepeatModeChanged(int r1) throws android.os.RemoteException;
}
