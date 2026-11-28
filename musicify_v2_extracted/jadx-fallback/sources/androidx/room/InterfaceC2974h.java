package androidx.room;

/* JADX INFO: renamed from: androidx.room.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2974h extends android.os.IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f33748b = null;

    /* JADX INFO: renamed from: androidx.room.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends android.os.Binder implements androidx.room.InterfaceC2974h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f33749f = 0;

        /* JADX INFO: renamed from: androidx.room.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0402a implements androidx.room.InterfaceC2974h {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public android.os.IBinder f33750f;

            @Override // androidx.room.InterfaceC2974h
            public final void D1(int r3, java.lang.String[] r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.room.InterfaceC2974h.f33748b     // Catch: java.lang.Throwable -> L1b
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1b
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1b
                    r0.writeStringArray(r4)     // Catch: java.lang.Throwable -> L1b
                    android.os.IBinder r2 = r2.f33750f     // Catch: java.lang.Throwable -> L1b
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

            @Override // androidx.room.InterfaceC2974h
            public final void H3(androidx.room.InterfaceC2973g r4, int r5) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.room.InterfaceC2974h.f33748b     // Catch: java.lang.Throwable -> L24
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L24
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L24
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L24
                    android.os.IBinder r3 = r3.f33750f     // Catch: java.lang.Throwable -> L24
                    r4 = 2
                    r5 = 0
                    r3.transact(r4, r0, r1, r5)     // Catch: java.lang.Throwable -> L24
                    r1.readException()     // Catch: java.lang.Throwable -> L24
                    r1.recycle()
                    r0.recycle()
                    return
                L24:
                    r3 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r3
            }

            @Override // android.os.IInterface
            public final android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.f33750f
                    return r0
            }

            @Override // androidx.room.InterfaceC2974h
            public final int u2(androidx.room.InterfaceC2973g r4, java.lang.String r5) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = androidx.room.InterfaceC2974h.f33748b     // Catch: java.lang.Throwable -> L28
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L28
                    r0.writeStrongInterface(r4)     // Catch: java.lang.Throwable -> L28
                    r0.writeString(r5)     // Catch: java.lang.Throwable -> L28
                    android.os.IBinder r3 = r3.f33750f     // Catch: java.lang.Throwable -> L28
                    r4 = 1
                    r5 = 0
                    r3.transact(r4, r0, r1, r5)     // Catch: java.lang.Throwable -> L28
                    r1.readException()     // Catch: java.lang.Throwable -> L28
                    int r3 = r1.readInt()     // Catch: java.lang.Throwable -> L28
                    r1.recycle()
                    r0.recycle()
                    return r3
                L28:
                    r3 = move-exception
                    r1.recycle()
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
        public final boolean onTransact(int r4, android.os.Parcel r5, android.os.Parcel r6, int r7) throws android.os.RemoteException {
                r3 = this;
                java.lang.String r0 = androidx.room.InterfaceC2974h.f33748b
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
                if (r4 == r1) goto L5d
                r2 = 2
                if (r4 == r2) goto L32
                r0 = 3
                if (r4 == r0) goto L24
                boolean r3 = super.onTransact(r4, r5, r6, r7)
                return r3
            L24:
                int r4 = r5.readInt()
                java.lang.String[] r5 = r5.createStringArray()
                androidx.room.MultiInstanceInvalidationService$a r3 = (androidx.room.MultiInstanceInvalidationService.a) r3
                r3.D1(r4, r5)
                return r1
            L32:
                android.os.IBinder r4 = r5.readStrongBinder()
                if (r4 != 0) goto L39
                goto L50
            L39:
                java.lang.String r7 = androidx.room.InterfaceC2973g.f33746a
                android.os.IInterface r7 = r4.queryLocalInterface(r7)
                if (r7 == 0) goto L49
                boolean r0 = r7 instanceof androidx.room.InterfaceC2973g
                if (r0 == 0) goto L49
                r0 = r7
                androidx.room.g r0 = (androidx.room.InterfaceC2973g) r0
                goto L50
            L49:
                androidx.room.g$a$a r0 = new androidx.room.g$a$a
                r0.<init>()
                r0.f33747f = r4
            L50:
                int r4 = r5.readInt()
                androidx.room.MultiInstanceInvalidationService$a r3 = (androidx.room.MultiInstanceInvalidationService.a) r3
                r3.H3(r0, r4)
                r6.writeNoException()
                return r1
            L5d:
                android.os.IBinder r4 = r5.readStrongBinder()
                if (r4 != 0) goto L64
                goto L7b
            L64:
                java.lang.String r7 = androidx.room.InterfaceC2973g.f33746a
                android.os.IInterface r7 = r4.queryLocalInterface(r7)
                if (r7 == 0) goto L74
                boolean r0 = r7 instanceof androidx.room.InterfaceC2973g
                if (r0 == 0) goto L74
                r0 = r7
                androidx.room.g r0 = (androidx.room.InterfaceC2973g) r0
                goto L7b
            L74:
                androidx.room.g$a$a r0 = new androidx.room.g$a$a
                r0.<init>()
                r0.f33747f = r4
            L7b:
                java.lang.String r4 = r5.readString()
                androidx.room.MultiInstanceInvalidationService$a r3 = (androidx.room.MultiInstanceInvalidationService.a) r3
                int r3 = r3.u2(r0, r4)
                r6.writeNoException()
                r6.writeInt(r3)
                return r1
        }
    }

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "androidx$room$IMultiInstanceInvalidationService"
            java.lang.String r0 = r2.replace(r0, r1)
            androidx.room.InterfaceC2974h.f33748b = r0
            return
    }

    void D1(int r1, java.lang.String[] r2) throws android.os.RemoteException;

    void H3(androidx.room.InterfaceC2973g r1, int r2) throws android.os.RemoteException;

    int u2(androidx.room.InterfaceC2973g r1, java.lang.String r2) throws android.os.RemoteException;
}
