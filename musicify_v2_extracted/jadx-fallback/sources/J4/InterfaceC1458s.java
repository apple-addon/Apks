package J4;

/* JADX INFO: renamed from: J4.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1458s extends android.os.IInterface {

    /* JADX INFO: renamed from: J4.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends android.os.Binder implements J4.InterfaceC1458s {

        /* JADX INFO: renamed from: J4.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0075a implements J4.InterfaceC1458s {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public android.os.IBinder f8992f;

            @Override // J4.InterfaceC1458s
            public final void R1(J4.InterfaceC1449q r3, android.os.Bundle r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaSessionService"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L20
                    r0.writeStrongInterface(r3)     // Catch: java.lang.Throwable -> L20
                    r3 = 1
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L20
                    r1 = 0
                    r4.writeToParcel(r0, r1)     // Catch: java.lang.Throwable -> L20
                    android.os.IBinder r2 = r2.f8992f     // Catch: java.lang.Throwable -> L20
                    r4 = 3001(0xbb9, float:4.205E-42)
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L20
                    r0.recycle()
                    return
                L20:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // android.os.IInterface
            public final android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.f8992f
                    return r0
            }
        }

        public static J4.InterfaceC1458s s(android.os.IBinder r2) {
                if (r2 != 0) goto L4
                r2 = 0
                return r2
            L4:
                java.lang.String r0 = "androidx.media3.session.IMediaSessionService"
                android.os.IInterface r0 = r2.queryLocalInterface(r0)
                if (r0 == 0) goto L13
                boolean r1 = r0 instanceof J4.InterfaceC1458s
                if (r1 == 0) goto L13
                J4.s r0 = (J4.InterfaceC1458s) r0
                return r0
            L13:
                J4.s$a$a r0 = new J4.s$a$a
                r0.<init>()
                r0.f8992f = r2
                return r0
        }

        @Override // android.os.IInterface
        public final android.os.IBinder asBinder() {
                r0 = this;
                return r0
        }

        @Override // android.os.Binder
        public final boolean onTransact(int r4, android.os.Parcel r5, android.os.Parcel r6, int r7) throws android.os.RemoteException {
                r3 = this;
                java.lang.String r0 = "androidx.media3.session.IMediaSessionService"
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
                r0 = 3001(0xbb9, float:4.205E-42)
                if (r4 == r0) goto L1f
                boolean r3 = super.onTransact(r4, r5, r6, r7)
                return r3
            L1f:
                android.os.IBinder r4 = r5.readStrongBinder()
                J4.q r4 = J4.InterfaceC1449q.a.s(r4)
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                int r7 = r5.readInt()
                if (r7 == 0) goto L34
                java.lang.Object r5 = r6.createFromParcel(r5)
                goto L35
            L34:
                r5 = 0
            L35:
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.k3$b r3 = (J4.AbstractServiceC1423k3.b) r3
                r3.R1(r4, r5)
                return r1
        }
    }

    void R1(J4.InterfaceC1449q r1, android.os.Bundle r2) throws android.os.RemoteException;
}
