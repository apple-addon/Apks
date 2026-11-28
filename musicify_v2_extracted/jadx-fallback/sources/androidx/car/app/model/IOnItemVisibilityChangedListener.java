package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface IOnItemVisibilityChangedListener extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class Default implements androidx.car.app.model.IOnItemVisibilityChangedListener {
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

        @Override // androidx.car.app.model.IOnItemVisibilityChangedListener
        public void onItemVisibilityChanged(int r1, int r2, androidx.car.app.IOnDoneCallback r3) throws android.os.RemoteException {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class Stub extends android.os.Binder implements androidx.car.app.model.IOnItemVisibilityChangedListener {
        static final int TRANSACTION_onItemVisibilityChanged = 2;

        /* JADX INFO: compiled from: MusicApp */
        public static class Proxy implements androidx.car.app.model.IOnItemVisibilityChangedListener {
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
                    java.lang.String r0 = androidx.car.app.model.IOnItemVisibilityChangedListener.DESCRIPTOR
                    return r0
            }

            @Override // androidx.car.app.model.IOnItemVisibilityChangedListener
            public void onItemVisibilityChanged(int r3, int r4, androidx.car.app.IOnDoneCallback r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.model.IOnItemVisibilityChangedListener.DESCRIPTOR     // Catch: java.lang.Throwable -> L1e
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1e
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1e
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1e
                    r0.writeStrongInterface(r5)     // Catch: java.lang.Throwable -> L1e
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1e
                    r3 = 0
                    r4 = 1
                    r5 = 2
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L1e
                    r0.recycle()
                    return
                L1e:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }
        }

        public Stub() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = androidx.car.app.model.IOnItemVisibilityChangedListener.DESCRIPTOR
                r1.attachInterface(r1, r0)
                return
        }

        public static androidx.car.app.model.IOnItemVisibilityChangedListener asInterface(android.os.IBinder r2) {
                if (r2 != 0) goto L4
                r2 = 0
                return r2
            L4:
                java.lang.String r0 = androidx.car.app.model.IOnItemVisibilityChangedListener.DESCRIPTOR
                android.os.IInterface r0 = r2.queryLocalInterface(r0)
                if (r0 == 0) goto L13
                boolean r1 = r0 instanceof androidx.car.app.model.IOnItemVisibilityChangedListener
                if (r1 == 0) goto L13
                androidx.car.app.model.IOnItemVisibilityChangedListener r0 = (androidx.car.app.model.IOnItemVisibilityChangedListener) r0
                return r0
            L13:
                androidx.car.app.model.IOnItemVisibilityChangedListener$Stub$Proxy r0 = new androidx.car.app.model.IOnItemVisibilityChangedListener$Stub$Proxy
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
                java.lang.String r0 = androidx.car.app.model.IOnItemVisibilityChangedListener.DESCRIPTOR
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
                int r4 = r5.readInt()
                int r6 = r5.readInt()
                android.os.IBinder r5 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r5 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r5)
                r3.onItemVisibilityChanged(r4, r6, r5)
                return r1
        }
    }

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "androidx$car$app$model$IOnItemVisibilityChangedListener"
            java.lang.String r0 = r2.replace(r0, r1)
            androidx.car.app.model.IOnItemVisibilityChangedListener.DESCRIPTOR = r0
            return
    }

    void onItemVisibilityChanged(int r1, int r2, androidx.car.app.IOnDoneCallback r3) throws android.os.RemoteException;
}
