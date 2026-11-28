package p067d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a extends android.os.IInterface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f56498e = null;

    /* JADX INFO: renamed from: d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractBinderC0655a extends android.os.Binder implements p067d.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f56499f = 0;

        /* JADX INFO: renamed from: d.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0656a implements p067d.a {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public android.os.IBinder f56500f;

            @Override // p067d.a
            public final void M1(int r3, android.os.Bundle r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = p067d.a.f56498e     // Catch: java.lang.Throwable -> L24
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L24
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L24
                    r3 = 0
                    r1 = 1
                    if (r4 == 0) goto L17
                    r0.writeInt(r1)     // Catch: java.lang.Throwable -> L24
                    r4.writeToParcel(r0, r3)     // Catch: java.lang.Throwable -> L24
                    goto L1a
                L17:
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L24
                L1a:
                    android.os.IBinder r2 = r2.f56500f     // Catch: java.lang.Throwable -> L24
                    r3 = 0
                    r2.transact(r1, r0, r3, r1)     // Catch: java.lang.Throwable -> L24
                    r0.recycle()
                    return
                L24:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // android.os.IInterface
            public final android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.f56500f
                    return r0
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
                java.lang.String r0 = p067d.a.f56498e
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
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                int r7 = r5.readInt()
                if (r7 == 0) goto L2e
                java.lang.Object r5 = r6.createFromParcel(r5)
                goto L2f
            L2e:
                r5 = 0
            L2f:
                android.os.Bundle r5 = (android.os.Bundle) r5
                d.b$b r3 = (p067d.b.BinderC0657b) r3
                r3.M1(r4, r5)
                return r1
        }
    }

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "android$support$v4$os$IResultReceiver"
            java.lang.String r0 = r2.replace(r0, r1)
            p067d.a.f56498e = r0
            return
    }

    void M1(int r1, android.os.Bundle r2) throws android.os.RemoteException;
}
