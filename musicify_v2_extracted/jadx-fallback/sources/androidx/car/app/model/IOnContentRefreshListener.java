package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface IOnContentRefreshListener extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class Default implements androidx.car.app.model.IOnContentRefreshListener {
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

        @Override // androidx.car.app.model.IOnContentRefreshListener
        public void onContentRefreshRequested(androidx.car.app.IOnDoneCallback r1) throws android.os.RemoteException {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class Stub extends android.os.Binder implements androidx.car.app.model.IOnContentRefreshListener {
        static final int TRANSACTION_onContentRefreshRequested = 2;

        /* JADX INFO: compiled from: MusicApp */
        public static class Proxy implements androidx.car.app.model.IOnContentRefreshListener {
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
                    java.lang.String r0 = androidx.car.app.model.IOnContentRefreshListener.DESCRIPTOR
                    return r0
            }

            @Override // androidx.car.app.model.IOnContentRefreshListener
            public void onContentRefreshRequested(androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.model.IOnContentRefreshListener.DESCRIPTOR     // Catch: java.lang.Throwable -> L18
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L18
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L18
                    android.os.IBinder r3 = r3.mRemote     // Catch: java.lang.Throwable -> L18
                    r4 = 0
                    r1 = 1
                    r2 = 2
                    r3.transact(r2, r0, r4, r1)     // Catch: java.lang.Throwable -> L18
                    r0.recycle()
                    return
                L18:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }
        }

        public Stub() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = androidx.car.app.model.IOnContentRefreshListener.DESCRIPTOR
                r1.attachInterface(r1, r0)
                return
        }

        public static androidx.car.app.model.IOnContentRefreshListener asInterface(android.os.IBinder r2) {
                if (r2 != 0) goto L4
                r2 = 0
                return r2
            L4:
                java.lang.String r0 = androidx.car.app.model.IOnContentRefreshListener.DESCRIPTOR
                android.os.IInterface r0 = r2.queryLocalInterface(r0)
                if (r0 == 0) goto L13
                boolean r1 = r0 instanceof androidx.car.app.model.IOnContentRefreshListener
                if (r1 == 0) goto L13
                androidx.car.app.model.IOnContentRefreshListener r0 = (androidx.car.app.model.IOnContentRefreshListener) r0
                return r0
            L13:
                androidx.car.app.model.IOnContentRefreshListener$Stub$Proxy r0 = new androidx.car.app.model.IOnContentRefreshListener$Stub$Proxy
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
                java.lang.String r0 = androidx.car.app.model.IOnContentRefreshListener.DESCRIPTOR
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
                if (r4 == r0) goto L1e
                boolean r3 = super.onTransact(r4, r5, r6, r7)
                return r3
            L1e:
                android.os.IBinder r4 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r4 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r4)
                r3.onContentRefreshRequested(r4)
                return r1
        }
    }

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "androidx$car$app$model$IOnContentRefreshListener"
            java.lang.String r0 = r2.replace(r0, r1)
            androidx.car.app.model.IOnContentRefreshListener.DESCRIPTOR = r0
            return
    }

    void onContentRefreshRequested(androidx.car.app.IOnDoneCallback r1) throws android.os.RemoteException;
}
