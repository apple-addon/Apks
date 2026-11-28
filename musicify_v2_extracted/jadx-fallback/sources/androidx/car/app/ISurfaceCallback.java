package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface ISurfaceCallback extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class Default implements androidx.car.app.ISurfaceCallback {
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

        @Override // androidx.car.app.ISurfaceCallback
        public void onClick(float r1, float r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onFling(float r1, float r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onScale(float r1, float r2, float r3) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onScroll(float r1, float r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onStableAreaChanged(android.graphics.Rect r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onSurfaceAvailable(A.a r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onSurfaceDestroyed(A.a r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onVisibleAreaChanged(android.graphics.Rect r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class Stub extends android.os.Binder implements androidx.car.app.ISurfaceCallback {
        static final int TRANSACTION_onClick = 9;
        static final int TRANSACTION_onFling = 7;
        static final int TRANSACTION_onScale = 8;
        static final int TRANSACTION_onScroll = 6;
        static final int TRANSACTION_onStableAreaChanged = 4;
        static final int TRANSACTION_onSurfaceAvailable = 2;
        static final int TRANSACTION_onSurfaceDestroyed = 5;
        static final int TRANSACTION_onVisibleAreaChanged = 3;

        /* JADX INFO: compiled from: MusicApp */
        public static class Proxy implements androidx.car.app.ISurfaceCallback {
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
                    java.lang.String r0 = androidx.car.app.ISurfaceCallback.DESCRIPTOR
                    return r0
            }

            @Override // androidx.car.app.ISurfaceCallback
            public void onClick(float r3, float r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ISurfaceCallback.DESCRIPTOR     // Catch: java.lang.Throwable -> L1c
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeFloat(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeFloat(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1c
                    r3 = 0
                    r4 = 1
                    r1 = 9
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // androidx.car.app.ISurfaceCallback
            public void onFling(float r3, float r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ISurfaceCallback.DESCRIPTOR     // Catch: java.lang.Throwable -> L1b
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1b
                    r0.writeFloat(r3)     // Catch: java.lang.Throwable -> L1b
                    r0.writeFloat(r4)     // Catch: java.lang.Throwable -> L1b
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1b
                    r3 = 0
                    r4 = 1
                    r1 = 7
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1b
                    r0.recycle()
                    return
                L1b:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // androidx.car.app.ISurfaceCallback
            public void onScale(float r3, float r4, float r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ISurfaceCallback.DESCRIPTOR     // Catch: java.lang.Throwable -> L1f
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeFloat(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeFloat(r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeFloat(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1f
                    r3 = 0
                    r4 = 1
                    r5 = 8
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // androidx.car.app.ISurfaceCallback
            public void onScroll(float r3, float r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ISurfaceCallback.DESCRIPTOR     // Catch: java.lang.Throwable -> L1b
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1b
                    r0.writeFloat(r3)     // Catch: java.lang.Throwable -> L1b
                    r0.writeFloat(r4)     // Catch: java.lang.Throwable -> L1b
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1b
                    r3 = 0
                    r4 = 1
                    r1 = 6
                    r2.transact(r1, r0, r3, r4)     // Catch: java.lang.Throwable -> L1b
                    r0.recycle()
                    return
                L1b:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // androidx.car.app.ISurfaceCallback
            public void onStableAreaChanged(android.graphics.Rect r3, androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ISurfaceCallback.DESCRIPTOR     // Catch: java.lang.Throwable -> L1b
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1b
                    androidx.car.app.ISurfaceCallback.a.a(r0, r3)     // Catch: java.lang.Throwable -> L1b
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L1b
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1b
                    r3 = 1
                    r4 = 4
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1b
                    r0.recycle()
                    return
                L1b:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // androidx.car.app.ISurfaceCallback
            public void onSurfaceAvailable(A.a r3, androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ISurfaceCallback.DESCRIPTOR     // Catch: java.lang.Throwable -> L1b
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1b
                    androidx.car.app.ISurfaceCallback.a.a(r0, r3)     // Catch: java.lang.Throwable -> L1b
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L1b
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1b
                    r3 = 1
                    r4 = 2
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1b
                    r0.recycle()
                    return
                L1b:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // androidx.car.app.ISurfaceCallback
            public void onSurfaceDestroyed(A.a r3, androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ISurfaceCallback.DESCRIPTOR     // Catch: java.lang.Throwable -> L1b
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1b
                    androidx.car.app.ISurfaceCallback.a.a(r0, r3)     // Catch: java.lang.Throwable -> L1b
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L1b
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1b
                    r3 = 1
                    r4 = 5
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1b
                    r0.recycle()
                    return
                L1b:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // androidx.car.app.ISurfaceCallback
            public void onVisibleAreaChanged(android.graphics.Rect r3, androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ISurfaceCallback.DESCRIPTOR     // Catch: java.lang.Throwable -> L1b
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1b
                    androidx.car.app.ISurfaceCallback.a.a(r0, r3)     // Catch: java.lang.Throwable -> L1b
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L1b
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1b
                    r3 = 1
                    r4 = 3
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1b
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
                java.lang.String r0 = androidx.car.app.ISurfaceCallback.DESCRIPTOR
                r1.attachInterface(r1, r0)
                return
        }

        public static androidx.car.app.ISurfaceCallback asInterface(android.os.IBinder r2) {
                if (r2 != 0) goto L4
                r2 = 0
                return r2
            L4:
                java.lang.String r0 = androidx.car.app.ISurfaceCallback.DESCRIPTOR
                android.os.IInterface r0 = r2.queryLocalInterface(r0)
                if (r0 == 0) goto L13
                boolean r1 = r0 instanceof androidx.car.app.ISurfaceCallback
                if (r1 == 0) goto L13
                androidx.car.app.ISurfaceCallback r0 = (androidx.car.app.ISurfaceCallback) r0
                return r0
            L13:
                androidx.car.app.ISurfaceCallback$Stub$Proxy r0 = new androidx.car.app.ISurfaceCallback$Stub$Proxy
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
                java.lang.String r0 = androidx.car.app.ISurfaceCallback.DESCRIPTOR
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
                r0 = 0
                switch(r4) {
                    case 2: goto La1;
                    case 3: goto L87;
                    case 4: goto L6d;
                    case 5: goto L53;
                    case 6: goto L47;
                    case 7: goto L3b;
                    case 8: goto L2b;
                    case 9: goto L1f;
                    default: goto L1a;
                }
            L1a:
                boolean r3 = super.onTransact(r4, r5, r6, r7)
                return r3
            L1f:
                float r4 = r5.readFloat()
                float r5 = r5.readFloat()
                r3.onClick(r4, r5)
                return r1
            L2b:
                float r4 = r5.readFloat()
                float r6 = r5.readFloat()
                float r5 = r5.readFloat()
                r3.onScale(r4, r6, r5)
                return r1
            L3b:
                float r4 = r5.readFloat()
                float r5 = r5.readFloat()
                r3.onFling(r4, r5)
                return r1
            L47:
                float r4 = r5.readFloat()
                float r5 = r5.readFloat()
                r3.onScroll(r4, r5)
                return r1
            L53:
                android.os.Parcelable$Creator<A.a> r4 = A.a.CREATOR
                int r6 = r5.readInt()
                if (r6 == 0) goto L5f
                java.lang.Object r0 = r4.createFromParcel(r5)
            L5f:
                A.a r0 = (A.a) r0
                android.os.IBinder r4 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r4 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r4)
                r3.onSurfaceDestroyed(r0, r4)
                return r1
            L6d:
                android.os.Parcelable$Creator r4 = android.graphics.Rect.CREATOR
                int r6 = r5.readInt()
                if (r6 == 0) goto L79
                java.lang.Object r0 = r4.createFromParcel(r5)
            L79:
                android.graphics.Rect r0 = (android.graphics.Rect) r0
                android.os.IBinder r4 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r4 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r4)
                r3.onStableAreaChanged(r0, r4)
                return r1
            L87:
                android.os.Parcelable$Creator r4 = android.graphics.Rect.CREATOR
                int r6 = r5.readInt()
                if (r6 == 0) goto L93
                java.lang.Object r0 = r4.createFromParcel(r5)
            L93:
                android.graphics.Rect r0 = (android.graphics.Rect) r0
                android.os.IBinder r4 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r4 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r4)
                r3.onVisibleAreaChanged(r0, r4)
                return r1
            La1:
                android.os.Parcelable$Creator<A.a> r4 = A.a.CREATOR
                int r6 = r5.readInt()
                if (r6 == 0) goto Lad
                java.lang.Object r0 = r4.createFromParcel(r5)
            Lad:
                A.a r0 = (A.a) r0
                android.os.IBinder r4 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r4 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r4)
                r3.onSurfaceAvailable(r0, r4)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(android.os.Parcel r2, android.os.Parcelable r3) {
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

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "androidx$car$app$ISurfaceCallback"
            java.lang.String r0 = r2.replace(r0, r1)
            androidx.car.app.ISurfaceCallback.DESCRIPTOR = r0
            return
    }

    void onClick(float r1, float r2) throws android.os.RemoteException;

    void onFling(float r1, float r2) throws android.os.RemoteException;

    void onScale(float r1, float r2, float r3) throws android.os.RemoteException;

    void onScroll(float r1, float r2) throws android.os.RemoteException;

    void onStableAreaChanged(android.graphics.Rect r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException;

    void onSurfaceAvailable(A.a r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException;

    void onSurfaceDestroyed(A.a r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException;

    void onVisibleAreaChanged(android.graphics.Rect r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException;
}
