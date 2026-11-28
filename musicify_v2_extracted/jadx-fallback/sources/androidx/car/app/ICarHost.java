package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface ICarHost extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class Default implements androidx.car.app.ICarHost {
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

        @Override // androidx.car.app.ICarHost
        public void finish() throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ICarHost
        public android.os.IBinder getHost(java.lang.String r1) throws android.os.RemoteException {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // androidx.car.app.ICarHost
        public void startCarApp(android.content.Intent r1) throws android.os.RemoteException {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class Stub extends android.os.Binder implements androidx.car.app.ICarHost {
        static final int TRANSACTION_finish = 4;
        static final int TRANSACTION_getHost = 3;
        static final int TRANSACTION_startCarApp = 2;

        /* JADX INFO: compiled from: MusicApp */
        public static class Proxy implements androidx.car.app.ICarHost {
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

            @Override // androidx.car.app.ICarHost
            public void finish() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.ICarHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L1e
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L1e
                    android.os.IBinder r4 = r4.mRemote     // Catch: java.lang.Throwable -> L1e
                    r2 = 4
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

            @Override // androidx.car.app.ICarHost
            public android.os.IBinder getHost(java.lang.String r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.ICarHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L25
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L25
                    r0.writeString(r4)     // Catch: java.lang.Throwable -> L25
                    android.os.IBinder r3 = r3.mRemote     // Catch: java.lang.Throwable -> L25
                    r4 = 3
                    r2 = 0
                    r3.transact(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> L25
                    r1.readException()     // Catch: java.lang.Throwable -> L25
                    android.os.IBinder r3 = r1.readStrongBinder()     // Catch: java.lang.Throwable -> L25
                    r1.recycle()
                    r0.recycle()
                    return r3
                L25:
                    r3 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r3
            }

            public java.lang.String getInterfaceDescriptor() {
                    r0 = this;
                    java.lang.String r0 = androidx.car.app.ICarHost.DESCRIPTOR
                    return r0
            }

            @Override // androidx.car.app.ICarHost
            public void startCarApp(android.content.Intent r5) throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.ICarHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L2b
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
                    r5 = 2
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
                java.lang.String r0 = androidx.car.app.ICarHost.DESCRIPTOR
                r1.attachInterface(r1, r0)
                return
        }

        public static androidx.car.app.ICarHost asInterface(android.os.IBinder r2) {
                if (r2 != 0) goto L4
                r2 = 0
                return r2
            L4:
                java.lang.String r0 = androidx.car.app.ICarHost.DESCRIPTOR
                android.os.IInterface r0 = r2.queryLocalInterface(r0)
                if (r0 == 0) goto L13
                boolean r1 = r0 instanceof androidx.car.app.ICarHost
                if (r1 == 0) goto L13
                androidx.car.app.ICarHost r0 = (androidx.car.app.ICarHost) r0
                return r0
            L13:
                androidx.car.app.ICarHost$Stub$Proxy r0 = new androidx.car.app.ICarHost$Stub$Proxy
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
                java.lang.String r0 = androidx.car.app.ICarHost.DESCRIPTOR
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
                if (r4 == r0) goto L3a
                r0 = 3
                if (r4 == r0) goto L2b
                r0 = 4
                if (r4 == r0) goto L24
                boolean r3 = super.onTransact(r4, r5, r6, r7)
                return r3
            L24:
                r3.finish()
                r6.writeNoException()
                goto L50
            L2b:
                java.lang.String r4 = r5.readString()
                android.os.IBinder r3 = r3.getHost(r4)
                r6.writeNoException()
                r6.writeStrongBinder(r3)
                goto L50
            L3a:
                android.os.Parcelable$Creator r4 = android.content.Intent.CREATOR
                int r7 = r5.readInt()
                if (r7 == 0) goto L47
                java.lang.Object r4 = r4.createFromParcel(r5)
                goto L48
            L47:
                r4 = 0
            L48:
                android.content.Intent r4 = (android.content.Intent) r4
                r3.startCarApp(r4)
                r6.writeNoException()
            L50:
                return r1
        }
    }

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "androidx$car$app$ICarHost"
            java.lang.String r0 = r2.replace(r0, r1)
            androidx.car.app.ICarHost.DESCRIPTOR = r0
            return
    }

    void finish() throws android.os.RemoteException;

    android.os.IBinder getHost(java.lang.String r1) throws android.os.RemoteException;

    void startCarApp(android.content.Intent r1) throws android.os.RemoteException;
}
