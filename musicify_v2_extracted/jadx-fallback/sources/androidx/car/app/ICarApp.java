package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface ICarApp extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class Default implements androidx.car.app.ICarApp {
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

        @Override // androidx.car.app.ICarApp
        public void getAppInfo(androidx.car.app.IOnDoneCallback r1) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ICarApp
        public void getManager(java.lang.String r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ICarApp
        public void onAppCreate(androidx.car.app.ICarHost r1, android.content.Intent r2, android.content.res.Configuration r3, androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ICarApp
        public void onAppPause(androidx.car.app.IOnDoneCallback r1) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ICarApp
        public void onAppResume(androidx.car.app.IOnDoneCallback r1) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ICarApp
        public void onAppStart(androidx.car.app.IOnDoneCallback r1) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ICarApp
        public void onAppStop(androidx.car.app.IOnDoneCallback r1) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ICarApp
        public void onConfigurationChanged(android.content.res.Configuration r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ICarApp
        public void onHandshakeCompleted(A.a r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException {
                r0 = this;
                return
        }

        @Override // androidx.car.app.ICarApp
        public void onNewIntent(android.content.Intent r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class Stub extends android.os.Binder implements androidx.car.app.ICarApp {
        static final int TRANSACTION_getAppInfo = 10;
        static final int TRANSACTION_getManager = 9;
        static final int TRANSACTION_onAppCreate = 2;
        static final int TRANSACTION_onAppPause = 5;
        static final int TRANSACTION_onAppResume = 4;
        static final int TRANSACTION_onAppStart = 3;
        static final int TRANSACTION_onAppStop = 6;
        static final int TRANSACTION_onConfigurationChanged = 8;
        static final int TRANSACTION_onHandshakeCompleted = 11;
        static final int TRANSACTION_onNewIntent = 7;

        /* JADX INFO: compiled from: MusicApp */
        public static class Proxy implements androidx.car.app.ICarApp {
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

            @Override // androidx.car.app.ICarApp
            public void getAppInfo(androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ICarApp.DESCRIPTOR     // Catch: java.lang.Throwable -> L19
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L19
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L19
                    android.os.IBinder r3 = r3.mRemote     // Catch: java.lang.Throwable -> L19
                    r4 = 0
                    r1 = 1
                    r2 = 10
                    r3.transact(r2, r0, r4, r1)     // Catch: java.lang.Throwable -> L19
                    r0.recycle()
                    return
                L19:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }

            public java.lang.String getInterfaceDescriptor() {
                    r0 = this;
                    java.lang.String r0 = androidx.car.app.ICarApp.DESCRIPTOR
                    return r0
            }

            @Override // androidx.car.app.ICarApp
            public void getManager(java.lang.String r3, androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ICarApp.DESCRIPTOR     // Catch: java.lang.Throwable -> L1c
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeString(r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L1c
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

            @Override // androidx.car.app.ICarApp
            public void onAppCreate(androidx.car.app.ICarHost r3, android.content.Intent r4, android.content.res.Configuration r5, androidx.car.app.IOnDoneCallback r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ICarApp.DESCRIPTOR     // Catch: java.lang.Throwable -> L21
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L21
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L21
                    androidx.car.app.ICarApp.a.b(r0, r4)     // Catch: java.lang.Throwable -> L21
                    androidx.car.app.ICarApp.a.b(r0, r5)     // Catch: java.lang.Throwable -> L21
                    r0.writeStrongInterface(r6)     // Catch: java.lang.Throwable -> L21
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L21
                    r3 = 1
                    r4 = 2
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L21
                    r0.recycle()
                    return
                L21:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // androidx.car.app.ICarApp
            public void onAppPause(androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ICarApp.DESCRIPTOR     // Catch: java.lang.Throwable -> L18
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L18
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L18
                    android.os.IBinder r3 = r3.mRemote     // Catch: java.lang.Throwable -> L18
                    r4 = 0
                    r1 = 1
                    r2 = 5
                    r3.transact(r2, r0, r4, r1)     // Catch: java.lang.Throwable -> L18
                    r0.recycle()
                    return
                L18:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }

            @Override // androidx.car.app.ICarApp
            public void onAppResume(androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ICarApp.DESCRIPTOR     // Catch: java.lang.Throwable -> L18
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L18
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L18
                    android.os.IBinder r3 = r3.mRemote     // Catch: java.lang.Throwable -> L18
                    r4 = 0
                    r1 = 1
                    r2 = 4
                    r3.transact(r2, r0, r4, r1)     // Catch: java.lang.Throwable -> L18
                    r0.recycle()
                    return
                L18:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }

            @Override // androidx.car.app.ICarApp
            public void onAppStart(androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ICarApp.DESCRIPTOR     // Catch: java.lang.Throwable -> L18
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L18
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L18
                    android.os.IBinder r3 = r3.mRemote     // Catch: java.lang.Throwable -> L18
                    r4 = 0
                    r1 = 1
                    r2 = 3
                    r3.transact(r2, r0, r4, r1)     // Catch: java.lang.Throwable -> L18
                    r0.recycle()
                    return
                L18:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }

            @Override // androidx.car.app.ICarApp
            public void onAppStop(androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ICarApp.DESCRIPTOR     // Catch: java.lang.Throwable -> L18
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L18
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L18
                    android.os.IBinder r3 = r3.mRemote     // Catch: java.lang.Throwable -> L18
                    r4 = 0
                    r1 = 1
                    r2 = 6
                    r3.transact(r2, r0, r4, r1)     // Catch: java.lang.Throwable -> L18
                    r0.recycle()
                    return
                L18:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }

            @Override // androidx.car.app.ICarApp
            public void onConfigurationChanged(android.content.res.Configuration r3, androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ICarApp.DESCRIPTOR     // Catch: java.lang.Throwable -> L1c
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    androidx.car.app.ICarApp.a.b(r0, r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1c
                    r3 = 1
                    r4 = 8
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // androidx.car.app.ICarApp
            public void onHandshakeCompleted(A.a r3, androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ICarApp.DESCRIPTOR     // Catch: java.lang.Throwable -> L1c
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    androidx.car.app.ICarApp.a.b(r0, r3)     // Catch: java.lang.Throwable -> L1c
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1c
                    r3 = 1
                    r4 = 11
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // androidx.car.app.ICarApp
            public void onNewIntent(android.content.Intent r3, androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.car.app.ICarApp.DESCRIPTOR     // Catch: java.lang.Throwable -> L1b
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1b
                    androidx.car.app.ICarApp.a.b(r0, r3)     // Catch: java.lang.Throwable -> L1b
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L1b
                    android.os.IBinder r2 = r2.mRemote     // Catch: java.lang.Throwable -> L1b
                    r3 = 1
                    r4 = 7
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
                java.lang.String r0 = androidx.car.app.ICarApp.DESCRIPTOR
                r1.attachInterface(r1, r0)
                return
        }

        public static androidx.car.app.ICarApp asInterface(android.os.IBinder r2) {
                if (r2 != 0) goto L4
                r2 = 0
                return r2
            L4:
                java.lang.String r0 = androidx.car.app.ICarApp.DESCRIPTOR
                android.os.IInterface r0 = r2.queryLocalInterface(r0)
                if (r0 == 0) goto L13
                boolean r1 = r0 instanceof androidx.car.app.ICarApp
                if (r1 == 0) goto L13
                androidx.car.app.ICarApp r0 = (androidx.car.app.ICarApp) r0
                return r0
            L13:
                androidx.car.app.ICarApp$Stub$Proxy r0 = new androidx.car.app.ICarApp$Stub$Proxy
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
                java.lang.String r0 = androidx.car.app.ICarApp.DESCRIPTOR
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
                    case 2: goto La9;
                    case 3: goto L9d;
                    case 4: goto L91;
                    case 5: goto L85;
                    case 6: goto L79;
                    case 7: goto L65;
                    case 8: goto L51;
                    case 9: goto L40;
                    case 10: goto L33;
                    case 11: goto L1e;
                    default: goto L19;
                }
            L19:
                boolean r3 = super.onTransact(r4, r5, r6, r7)
                return r3
            L1e:
                android.os.Parcelable$Creator<A.a> r4 = A.a.CREATOR
                java.lang.Object r4 = androidx.car.app.ICarApp.a.a(r5, r4)
                A.a r4 = (A.a) r4
                android.os.IBinder r5 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r5 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r5)
                r3.onHandshakeCompleted(r4, r5)
                goto Lcc
            L33:
                android.os.IBinder r4 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r4 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r4)
                r3.getAppInfo(r4)
                goto Lcc
            L40:
                java.lang.String r4 = r5.readString()
                android.os.IBinder r5 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r5 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r5)
                r3.getManager(r4, r5)
                goto Lcc
            L51:
                android.os.Parcelable$Creator r4 = android.content.res.Configuration.CREATOR
                java.lang.Object r4 = androidx.car.app.ICarApp.a.a(r5, r4)
                android.content.res.Configuration r4 = (android.content.res.Configuration) r4
                android.os.IBinder r5 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r5 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r5)
                r3.onConfigurationChanged(r4, r5)
                goto Lcc
            L65:
                android.os.Parcelable$Creator r4 = android.content.Intent.CREATOR
                java.lang.Object r4 = androidx.car.app.ICarApp.a.a(r5, r4)
                android.content.Intent r4 = (android.content.Intent) r4
                android.os.IBinder r5 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r5 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r5)
                r3.onNewIntent(r4, r5)
                goto Lcc
            L79:
                android.os.IBinder r4 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r4 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r4)
                r3.onAppStop(r4)
                goto Lcc
            L85:
                android.os.IBinder r4 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r4 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r4)
                r3.onAppPause(r4)
                goto Lcc
            L91:
                android.os.IBinder r4 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r4 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r4)
                r3.onAppResume(r4)
                goto Lcc
            L9d:
                android.os.IBinder r4 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r4 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r4)
                r3.onAppStart(r4)
                goto Lcc
            La9:
                android.os.IBinder r4 = r5.readStrongBinder()
                androidx.car.app.ICarHost r4 = androidx.car.app.ICarHost.Stub.asInterface(r4)
                android.os.Parcelable$Creator r6 = android.content.Intent.CREATOR
                java.lang.Object r6 = androidx.car.app.ICarApp.a.a(r5, r6)
                android.content.Intent r6 = (android.content.Intent) r6
                android.os.Parcelable$Creator r7 = android.content.res.Configuration.CREATOR
                java.lang.Object r7 = androidx.car.app.ICarApp.a.a(r5, r7)
                android.content.res.Configuration r7 = (android.content.res.Configuration) r7
                android.os.IBinder r5 = r5.readStrongBinder()
                androidx.car.app.IOnDoneCallback r5 = androidx.car.app.IOnDoneCallback.Stub.asInterface(r5)
                r3.onAppCreate(r4, r6, r7, r5)
            Lcc:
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

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "androidx$car$app$ICarApp"
            java.lang.String r0 = r2.replace(r0, r1)
            androidx.car.app.ICarApp.DESCRIPTOR = r0
            return
    }

    void getAppInfo(androidx.car.app.IOnDoneCallback r1) throws android.os.RemoteException;

    void getManager(java.lang.String r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException;

    void onAppCreate(androidx.car.app.ICarHost r1, android.content.Intent r2, android.content.res.Configuration r3, androidx.car.app.IOnDoneCallback r4) throws android.os.RemoteException;

    void onAppPause(androidx.car.app.IOnDoneCallback r1) throws android.os.RemoteException;

    void onAppResume(androidx.car.app.IOnDoneCallback r1) throws android.os.RemoteException;

    void onAppStart(androidx.car.app.IOnDoneCallback r1) throws android.os.RemoteException;

    void onAppStop(androidx.car.app.IOnDoneCallback r1) throws android.os.RemoteException;

    void onConfigurationChanged(android.content.res.Configuration r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException;

    void onHandshakeCompleted(A.a r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException;

    void onNewIntent(android.content.Intent r1, androidx.car.app.IOnDoneCallback r2) throws android.os.RemoteException;
}
