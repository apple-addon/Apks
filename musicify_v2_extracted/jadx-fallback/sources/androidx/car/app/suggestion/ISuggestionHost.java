package androidx.car.app.suggestion;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface ISuggestionHost extends android.os.IInterface {
    public static final java.lang.String DESCRIPTOR = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class Default implements androidx.car.app.suggestion.ISuggestionHost {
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

        @Override // androidx.car.app.suggestion.ISuggestionHost
        public void updateSuggestions(A.a r1) throws android.os.RemoteException {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class Stub extends android.os.Binder implements androidx.car.app.suggestion.ISuggestionHost {
        static final int TRANSACTION_updateSuggestions = 2;

        /* JADX INFO: compiled from: MusicApp */
        public static class Proxy implements androidx.car.app.suggestion.ISuggestionHost {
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
                    java.lang.String r0 = androidx.car.app.suggestion.ISuggestionHost.DESCRIPTOR
                    return r0
            }

            @Override // androidx.car.app.suggestion.ISuggestionHost
            public void updateSuggestions(A.a r5) throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.car.app.suggestion.ISuggestionHost.DESCRIPTOR     // Catch: java.lang.Throwable -> L2b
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
                java.lang.String r0 = androidx.car.app.suggestion.ISuggestionHost.DESCRIPTOR
                r1.attachInterface(r1, r0)
                return
        }

        public static androidx.car.app.suggestion.ISuggestionHost asInterface(android.os.IBinder r2) {
                if (r2 != 0) goto L4
                r2 = 0
                return r2
            L4:
                java.lang.String r0 = androidx.car.app.suggestion.ISuggestionHost.DESCRIPTOR
                android.os.IInterface r0 = r2.queryLocalInterface(r0)
                if (r0 == 0) goto L13
                boolean r1 = r0 instanceof androidx.car.app.suggestion.ISuggestionHost
                if (r1 == 0) goto L13
                androidx.car.app.suggestion.ISuggestionHost r0 = (androidx.car.app.suggestion.ISuggestionHost) r0
                return r0
            L13:
                androidx.car.app.suggestion.ISuggestionHost$Stub$Proxy r0 = new androidx.car.app.suggestion.ISuggestionHost$Stub$Proxy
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
                java.lang.String r0 = androidx.car.app.suggestion.ISuggestionHost.DESCRIPTOR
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
                android.os.Parcelable$Creator<A.a> r4 = A.a.CREATOR
                int r7 = r5.readInt()
                if (r7 == 0) goto L2b
                java.lang.Object r4 = r4.createFromParcel(r5)
                goto L2c
            L2b:
                r4 = 0
            L2c:
                A.a r4 = (A.a) r4
                r3.updateSuggestions(r4)
                r6.writeNoException()
                return r1
        }
    }

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "androidx$car$app$suggestion$ISuggestionHost"
            java.lang.String r0 = r2.replace(r0, r1)
            androidx.car.app.suggestion.ISuggestionHost.DESCRIPTOR = r0
            return
    }

    void updateSuggestions(A.a r1) throws android.os.RemoteException;
}
