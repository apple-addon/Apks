package androidx.room;

/* JADX INFO: renamed from: androidx.room.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2973g extends android.os.IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String f33746a = null;

    /* JADX INFO: renamed from: androidx.room.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends android.os.Binder implements androidx.room.InterfaceC2973g {

        /* JADX INFO: renamed from: androidx.room.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0401a implements androidx.room.InterfaceC2973g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public android.os.IBinder f33747f;

            @Override // android.os.IInterface
            public final android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.f33747f
                    return r0
            }

            @Override // androidx.room.InterfaceC2973g
            public final void d0(java.lang.String[] r3) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = androidx.room.InterfaceC2973g.f33746a     // Catch: java.lang.Throwable -> L17
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L17
                    r0.writeStringArray(r3)     // Catch: java.lang.Throwable -> L17
                    android.os.IBinder r2 = r2.f33747f     // Catch: java.lang.Throwable -> L17
                    r3 = 0
                    r1 = 1
                    r2.transact(r1, r0, r3, r1)     // Catch: java.lang.Throwable -> L17
                    r0.recycle()
                    return
                L17:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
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
                java.lang.String r0 = androidx.room.InterfaceC2973g.f33746a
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
                if (r4 == r1) goto L1d
                boolean r3 = super.onTransact(r4, r5, r6, r7)
                return r3
            L1d:
                java.lang.String[] r4 = r5.createStringArray()
                androidx.room.o$a r3 = (androidx.room.C2981o.a) r3
                r3.d0(r4)
                return r1
        }
    }

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "androidx$room$IMultiInstanceInvalidationCallback"
            java.lang.String r0 = r2.replace(r0, r1)
            androidx.room.InterfaceC2973g.f33746a = r0
            return
    }

    void d0(java.lang.String[] r1) throws android.os.RemoteException;
}
