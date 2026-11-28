package androidx.car.app.navigation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface INavigationHost extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class Default implements androidx.car.app.navigation.INavigationHost {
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

        @Override // androidx.car.app.navigation.INavigationHost
        public void navigationEnded() throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.navigation.INavigationHost
        public void navigationStarted() throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.navigation.INavigationHost
        public void updateTrip(A.a r1) throws android.os.RemoteException {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class Stub extends android.os.Binder implements androidx.car.app.navigation.INavigationHost {
        static final int TRANSACTION_navigationEnded = 3;
        static final int TRANSACTION_navigationStarted = 2;
        static final int TRANSACTION_updateTrip = 4;

        /* JADX INFO: compiled from: MusicApp */
        public static class Proxy implements androidx.car.app.navigation.INavigationHost {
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

            public java.lang.String getInterfaceDescriptor() {
                    r0 = this;
                    java.lang.String r0 = androidx.car.app.navigation.INavigationHost.DESCRIPTOR
                    return r0
            }

            @Override // androidx.car.app.navigation.INavigationHost
            public void navigationEnded() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.navigation.INavigationHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L1e
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L1e
                    android.os.IBinder r4 = r4.mRemote     // Catch: java.lang.Throwable -> L1e
                    r2 = 3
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

            @Override // androidx.car.app.navigation.INavigationHost
            public void navigationStarted() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.navigation.INavigationHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L1e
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

            @Override // androidx.car.app.navigation.INavigationHost
            public void updateTrip(A.a r5) throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.navigation.INavigationHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L2b
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L2b
                    r2 = 0
                    if (r5 == 0) goto L18
                    r3 = 1
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L2b
                    r5.writeToParcel(r0, r2)     // Catch: java.lang.Throwable -> L2b
                    goto L1b
                L18:
                    r0.writeInt(r2)     // Catch: java.lang.Throwable -> L2b
                L1b:
                    android.os.IBinder r4 = r4.mRemote     // Catch: java.lang.Throwable -> L2b
                    r5 = 4
                    r4.transact(r5, r0, r1, r2)     // Catch: java.lang.Throwable -> L2b
                    r1.readException()     // Catch: java.lang.Throwable -> L2b
                    r1.recycle()
                    r0.recycle()
                    return
                L2b:
                    r4 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r4
            }
        }

        public Stub() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = androidx.car.app.navigation.INavigationHost.DESCRIPTOR
                r1.attachInterface(r1, r0)
                return
        }

        public static androidx.car.app.navigation.INavigationHost asInterface(android.os.IBinder r2) {
                if (r2 != 0) goto L4
                r2 = 0
                return r2
            L4:
                java.lang.String r0 = androidx.car.app.navigation.INavigationHost.DESCRIPTOR
                android.os.IInterface r0 = r2.queryLocalInterface(r0)
                if (r0 == 0) goto L13
                boolean r1 = r0 instanceof androidx.car.app.navigation.INavigationHost
                if (r1 == 0) goto L13
                androidx.car.app.navigation.INavigationHost r0 = (androidx.car.app.navigation.INavigationHost) r0
                return r0
            L13:
                androidx.car.app.navigation.INavigationHost$Stub$Proxy r0 = new androidx.car.app.navigation.INavigationHost$Stub$Proxy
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
                java.lang.String r0 = androidx.car.app.navigation.INavigationHost.DESCRIPTOR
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
                r0 = 2
                if (r4 == r0) goto L42
                r0 = 3
                if (r4 == r0) goto L3b
                r0 = 4
                if (r4 == r0) goto L24
                boolean r3 = super.onTransact(r4, r5, r6, r7)
                return r3
            L24:
                android.os.Parcelable$Creator<A.a> r4 = A.a.CREATOR
                int r7 = r5.readInt()
                if (r7 == 0) goto L31
                java.lang.Object r4 = r4.createFromParcel(r5)
                goto L32
            L31:
                r4 = 0
            L32:
                A.a r4 = (A.a) r4
                r3.updateTrip(r4)
                r6.writeNoException()
                goto L48
            L3b:
                r3.navigationEnded()
                r6.writeNoException()
                goto L48
            L42:
                r3.navigationStarted()
                r6.writeNoException()
            L48:
                return r1
        }
    }

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "androidx$car$app$navigation$INavigationHost"
            java.lang.String r0 = r2.replace(r0, r1)
            androidx.car.app.navigation.INavigationHost.DESCRIPTOR = r0
            return
    }

    void navigationEnded() throws android.os.RemoteException;

    void navigationStarted() throws android.os.RemoteException;

    void updateTrip(A.a r1) throws android.os.RemoteException;
}
