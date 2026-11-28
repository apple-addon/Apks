package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I implements p283ne.InterfaceC5535j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.os.IBinder f65913f;

    public I(android.os.IBinder r1) {
            r0 = this;
            r0.<init>()
            r0.f65913f = r1
            return
    }

    @Override // p283ne.InterfaceC5535j
    public final void E1(p283ne.T r4, p283ne.C5531f r5) throws android.os.RemoteException {
            r3 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            android.os.Parcel r1 = android.os.Parcel.obtain()
            java.lang.String r2 = "com.google.android.gms.common.internal.IGmsServiceBroker"
            r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L29
            r0.writeStrongBinder(r4)     // Catch: java.lang.Throwable -> L29
            r4 = 1
            r0.writeInt(r4)     // Catch: java.lang.Throwable -> L29
            r4 = 0
            p283ne.b0.a(r5, r0, r4)     // Catch: java.lang.Throwable -> L29
            android.os.IBinder r3 = r3.f65913f     // Catch: java.lang.Throwable -> L29
            r5 = 46
            r3.transact(r5, r0, r1, r4)     // Catch: java.lang.Throwable -> L29
            r1.readException()     // Catch: java.lang.Throwable -> L29
            r1.recycle()
            r0.recycle()
            return
        L29:
            r3 = move-exception
            r1.recycle()
            r0.recycle()
            throw r3
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
            r0 = this;
            android.os.IBinder r0 = r0.f65913f
            return r0
    }
}
