package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface ISearchCallback extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class Default implements androidx.car.app.model.ISearchCallback {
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

        @Override // androidx.car.app.model.ISearchCallback
        public void onSearchSubmitted(java.lang.String r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.model.ISearchCallback
        public void onSearchTextChanged(java.lang.String r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class Stub extends android.os.Binder implements androidx.car.app.model.ISearchCallback {
        static final int TRANSACTION_onSearchSubmitted = 3;
        static final int TRANSACTION_onSearchTextChanged = 2;

        /* JADX INFO: compiled from: MusicApp */
        public static class Proxy implements androidx.car.app.model.ISearchCallback {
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
                    java.lang.String r0 = androidx.car.app.model.ISearchCallback.DESCRIPTOR
                    return r0
            }

            @Override // androidx.car.app.model.ISearchCallback
            public void onSearchSubmitted(java.lang.String r3, androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.model.ISearchCallback.DESCRIPTOR     // Catch: java.lang.Throwable -> L1b
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1b
                    r0.writeString(r3)     // Catch: java.lang.Throwable -> L1b
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L1b
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1b
                    r3 = 0
                    r4 = 1
                    r1 = 3
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1b
                    r0.recycle()
                    return
                L1b:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // androidx.car.app.model.ISearchCallback
            public void onSearchTextChanged(java.lang.String r3, androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.model.ISearchCallback.DESCRIPTOR     // Catch: java.lang.Throwable -> L1b
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1b
                    r0.writeString(r3)     // Catch: java.lang.Throwable -> L1b
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L1b
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1b
                    r3 = 0
                    r4 = 1
                    r1 = 2
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1b
                    r0.recycle()
                    return
                L1b:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }
        }

        public Stub() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = androidx.car.app.model.ISearchCallback.DESCRIPTOR
                r1.attachInterface(r1, r0)
                return
        }

        public static androidx.car.app.model.ISearchCallback asInterface(android.os.IBinder r2) {
                if (r2 != 0) goto L4
                r2 = 0
                return r2
            L4:
                java.lang.String r0 = androidx.car.app.model.ISearchCallback.DESCRIPTOR
                android.os.IInterface r0 = r2.queryLocalInterface(r0)
                if (r0 == 0) goto L13
                boolean r1 = r0 instanceof androidx.car.app.model.ISearchCallback
                if (r1 == 0) goto L13
                androidx.car.app.model.ISearchCallback r0 = (androidx.car.app.model.ISearchCallback) r0
                return r0
            L13:
                androidx.car.app.model.ISearchCallback$Stub$Proxy r0 = new androidx.car.app.model.ISearchCallback$Stub$Proxy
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
                java.lang.String r0 = androidx.car.app.model.ISearchCallback.DESCRIPTOR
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
                if (r4 == r0) goto L31
                r0 = 3
                if (r4 == r0) goto L21
                boolean r3 = super.onTransact(r4, r5, r6, r7)
                return r3
            L21:
                java.lang.String r4 = r5.readString()
                android.os.IBinder r5 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r5 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r5)
                r3.onSearchSubmitted(r4, r5)
                goto L40
            L31:
                java.lang.String r4 = r5.readString()
                android.os.IBinder r5 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r5 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r5)
                r3.onSearchTextChanged(r4, r5)
            L40:
                return r1
        }
    }

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "androidx$car$app$model$ISearchCallback"
            java.lang.String r0 = r2.replace(r0, r1)
            androidx.car.app.model.ISearchCallback.DESCRIPTOR = r0
            return
    }

    void onSearchSubmitted(java.lang.String r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException;

    void onSearchTextChanged(java.lang.String r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException;
}
