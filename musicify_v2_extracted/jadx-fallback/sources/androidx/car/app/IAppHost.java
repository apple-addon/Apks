package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface IAppHost extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class Default implements androidx.car.app.IAppHost {
        public Default() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // androidx.car.app.IAppHost
        public void dismissAlert(int r1) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.IAppHost
        public void invalidate() throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.IAppHost
        public A.a openMicrophone(A.a r1) throws android.os.RemoteException {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // androidx.car.app.IAppHost
        public void sendLocation(android.location.Location r1) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.IAppHost
        public void setSurfaceCallback(androidx.car.app.ISurfaceCallback r1) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.IAppHost
        public void showAlert(A.a r1) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.IAppHost
        public void showToast(java.lang.CharSequence r1, int r2) throws android.os.RemoteException {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class Stub extends android.os.Binder implements androidx.car.app.IAppHost {
        static final int TRANSACTION_dismissAlert = 7;
        static final int TRANSACTION_invalidate = 2;
        static final int TRANSACTION_openMicrophone = 8;
        static final int TRANSACTION_sendLocation = 5;
        static final int TRANSACTION_setSurfaceCallback = 4;
        static final int TRANSACTION_showAlert = 6;
        static final int TRANSACTION_showToast = 3;

        /* JADX INFO: compiled from: MusicApp */
        public static class Proxy implements androidx.car.app.IAppHost {
            private android.os.IBinder mRemote;

            public Proxy(android.os.IBinder r1) {
                    r0 = this;
                    r0.<init>()
                    r0.mRemote = r1
                    return
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.mRemote
                    return r0
            }

            @Override // androidx.car.app.IAppHost
            public void dismissAlert(int r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.IAppHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L21
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L21
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L21
                    android.os.IBinder r3 = r3.mRemote     // Catch: java.lang.Throwable -> L21
                    r4 = 7
                    r2 = 0
                    r3.transact(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> L21
                    r1.readException()     // Catch: java.lang.Throwable -> L21
                    r1.recycle()
                    r0.recycle()
                    return
                L21:
                    r3 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r3
            }

            public java.lang.String getInterfaceDescriptor() {
                    r0 = this;
                    java.lang.String r0 = androidx.car.app.IAppHost.DESCRIPTOR
                    return r0
            }

            @Override // androidx.car.app.IAppHost
            public void invalidate() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.IAppHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L1e
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L1e
                    android.os.IBinder r4 = r4.mRemote     // Catch: java.lang.Throwable -> L1e
                    r2 = 2
                    r3 = 0
                    r4.transact(r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L1e
                    r1.readException()     // Catch: java.lang.Throwable -> L1e
                    r1.recycle()
                    r0.recycle()
                    return
                L1e:
                    r4 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r4
            }

            @Override // androidx.car.app.IAppHost
            public A.a openMicrophone(A.a r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.IAppHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L2a
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L2a
                    r2 = 0
                    androidx.car.app.IAppHost.a.b(r0, r4, r2)     // Catch: java.lang.Throwable -> L2a
                    android.os.IBinder r3 = r3.mRemote     // Catch: java.lang.Throwable -> L2a
                    r4 = 8
                    r3.transact(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> L2a
                    r1.readException()     // Catch: java.lang.Throwable -> L2a
                    android.os.Parcelable$Creator<A.a> r3 = A.a.CREATOR     // Catch: java.lang.Throwable -> L2a
                    java.lang.Object r3 = androidx.car.app.IAppHost.a.a(r1, r3)     // Catch: java.lang.Throwable -> L2a
                    A.a r3 = (A.a) r3     // Catch: java.lang.Throwable -> L2a
                    r1.recycle()
                    r0.recycle()
                    return r3
                L2a:
                    r3 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r3
            }

            @Override // androidx.car.app.IAppHost
            public void sendLocation(android.location.Location r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.IAppHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L21
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L21
                    r2 = 0
                    androidx.car.app.IAppHost.a.b(r0, r4, r2)     // Catch: java.lang.Throwable -> L21
                    android.os.IBinder r3 = r3.mRemote     // Catch: java.lang.Throwable -> L21
                    r4 = 5
                    r3.transact(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> L21
                    r1.readException()     // Catch: java.lang.Throwable -> L21
                    r1.recycle()
                    r0.recycle()
                    return
                L21:
                    r3 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r3
            }

            @Override // androidx.car.app.IAppHost
            public void setSurfaceCallback(androidx.car.app.ISurfaceCallback r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.IAppHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L21
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L21
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L21
                    android.os.IBinder r3 = r3.mRemote     // Catch: java.lang.Throwable -> L21
                    r4 = 4
                    r2 = 0
                    r3.transact(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> L21
                    r1.readException()     // Catch: java.lang.Throwable -> L21
                    r1.recycle()
                    r0.recycle()
                    return
                L21:
                    r3 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r3
            }

            @Override // androidx.car.app.IAppHost
            public void showAlert(A.a r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.IAppHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L21
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L21
                    r2 = 0
                    androidx.car.app.IAppHost.a.b(r0, r4, r2)     // Catch: java.lang.Throwable -> L21
                    android.os.IBinder r3 = r3.mRemote     // Catch: java.lang.Throwable -> L21
                    r4 = 6
                    r3.transact(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> L21
                    r1.readException()     // Catch: java.lang.Throwable -> L21
                    r1.recycle()
                    r0.recycle()
                    return
                L21:
                    r3 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r3
            }

            @Override // androidx.car.app.IAppHost
            public void showToast(java.lang.CharSequence r5, int r6) throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.IAppHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L18
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L18
                    r2 = 0
                    if (r5 == 0) goto L1a
                    r3 = 1
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L18
                    android.text.TextUtils.writeToParcel(r5, r0, r2)     // Catch: java.lang.Throwable -> L18
                    goto L1d
                L18:
                    r4 = move-exception
                    goto L30
                L1a:
                    r0.writeInt(r2)     // Catch: java.lang.Throwable -> L18
                L1d:
                    r0.writeInt(r6)     // Catch: java.lang.Throwable -> L18
                    android.os.IBinder r4 = r4.mRemote     // Catch: java.lang.Throwable -> L18
                    r5 = 3
                    r4.transact(r5, r0, r1, r2)     // Catch: java.lang.Throwable -> L18
                    r1.readException()     // Catch: java.lang.Throwable -> L18
                    r1.recycle()
                    r0.recycle()
                    return
                L30:
                    r1.recycle()
                    r0.recycle()
                    throw r4
            }
        }

        public Stub() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = androidx.car.app.IAppHost.DESCRIPTOR
                r1.attachInterface(r1, r0)
                return
        }

        public static androidx.car.app.IAppHost asInterface(android.os.IBinder r2) {
                if (r2 != 0) goto L4
                r2 = 0
                return r2
            L4:
                java.lang.String r0 = androidx.car.app.IAppHost.DESCRIPTOR
                android.os.IInterface r0 = r2.queryLocalInterface(r0)
                if (r0 == 0) goto L13
                boolean r1 = r0 instanceof androidx.car.app.IAppHost
                if (r1 == 0) goto L13
                androidx.car.app.IAppHost r0 = (androidx.car.app.IAppHost) r0
                return r0
            L13:
                androidx.car.app.IAppHost$Stub$Proxy r0 = new androidx.car.app.IAppHost$Stub$Proxy
                r0.<init>(r2)
                return r0
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
                r0 = this;
                return r0
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, android.os.Parcel r5, android.os.Parcel r6, int r7) throws android.os.RemoteException {
                r3 = this;
                java.lang.String r0 = androidx.car.app.IAppHost.DESCRIPTOR
                r1 = 1
                if (r4 < r1) goto Ld
                r2 = 16777215(0xffffff, float:2.3509886E-38)
                if (r4 > r2) goto Ld
                r5.enforceInterface(r0)
            Ld:
                r2 = 1598968902(0x5f4e5446, float:1.4867585E19)
                if (r4 != r2) goto L16
                r6.writeString(r0)
                return r1
            L16:
                switch(r4) {
                    case 2: goto L7c;
                    case 3: goto L69;
                    case 4: goto L5a;
                    case 5: goto L4b;
                    case 6: goto L3c;
                    case 7: goto L31;
                    case 8: goto L1e;
                    default: goto L19;
                }
            L19:
                boolean r3 = super.onTransact(r4, r5, r6, r7)
                return r3
            L1e:
                android.os.Parcelable$Creator<A.a> r4 = A.a.CREATOR
                java.lang.Object r4 = androidx.car.app.IAppHost.a.a(r5, r4)
                A.a r4 = (A.a) r4
                A.a r3 = r3.openMicrophone(r4)
                r6.writeNoException()
                androidx.car.app.IAppHost.a.b(r6, r3, r1)
                goto L82
            L31:
                int r4 = r5.readInt()
                r3.dismissAlert(r4)
                r6.writeNoException()
                goto L82
            L3c:
                android.os.Parcelable$Creator<A.a> r4 = A.a.CREATOR
                java.lang.Object r4 = androidx.car.app.IAppHost.a.a(r5, r4)
                A.a r4 = (A.a) r4
                r3.showAlert(r4)
                r6.writeNoException()
                goto L82
            L4b:
                android.os.Parcelable$Creator r4 = android.location.Location.CREATOR
                java.lang.Object r4 = androidx.car.app.IAppHost.a.a(r5, r4)
                android.location.Location r4 = (android.location.Location) r4
                r3.sendLocation(r4)
                r6.writeNoException()
                goto L82
            L5a:
                android.os.IBinder r4 = r5.readStrongBinder()
                androidx.car.app.ISurfaceCallback r4 = androidx.car.app.ISurfaceCallback.Stub.asInterface(r4)
                r3.setSurfaceCallback(r4)
                r6.writeNoException()
                goto L82
            L69:
                android.os.Parcelable$Creator r4 = android.text.TextUtils.CHAR_SEQUENCE_CREATOR
                java.lang.Object r4 = androidx.car.app.IAppHost.a.a(r5, r4)
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                int r5 = r5.readInt()
                r3.showToast(r4, r5)
                r6.writeNoException()
                goto L82
            L7c:
                r3.invalidate()
                r6.writeNoException()
            L82:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static java.lang.Object a(android.os.Parcel r1, android.os.Parcelable.Creator r2) {
                int r0 = r1.readInt()
                if (r0 == 0) goto Lb
                java.lang.Object r1 = r2.createFromParcel(r1)
                return r1
            Lb:
                r1 = 0
                return r1
        }

        public static void b(android.os.Parcel r1, android.os.Parcelable r2, int r3) {
                if (r2 == 0) goto La
                r0 = 1
                r1.writeInt(r0)
                r2.writeToParcel(r1, r3)
                return
            La:
                r2 = 0
                r1.writeInt(r2)
                return
        }
    }

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "androidx$car$app$IAppHost"
            java.lang.String r0 = r2.replace(r0, r1)
            androidx.car.app.IAppHost.DESCRIPTOR = r0
            return
    }

    void dismissAlert(int r1) throws android.os.RemoteException;

    void invalidate() throws android.os.RemoteException;

    A.a openMicrophone(A.a r1) throws android.os.RemoteException;

    void sendLocation(android.location.Location r1) throws android.os.RemoteException;

    void setSurfaceCallback(androidx.car.app.ISurfaceCallback r1) throws android.os.RemoteException;

    void showAlert(A.a r1) throws android.os.RemoteException;

    void showToast(java.lang.CharSequence r1, int r2) throws android.os.RemoteException;
}
