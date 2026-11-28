package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements Rf.y, android.os.IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.os.IBinder f18295f;

    public w(android.os.IBinder r1) {
            r0 = this;
            r0.<init>()
            r0.f18295f = r1
            return
    }

    @Override // Rf.y
    public final void C1(android.os.Bundle r4, Mf.m r5) throws android.os.RemoteException {
            r3 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            java.lang.String r1 = "com.google.android.play.core.integrity.protocol.IExpressIntegrityService"
            r0.writeInterfaceToken(r1)
            int r1 = Rf.t.f18292a
            r1 = 1
            r0.writeInt(r1)
            r2 = 0
            r4.writeToParcel(r0, r2)
            r0.writeStrongBinder(r5)
            android.os.IBinder r3 = r3.f18295f     // Catch: java.lang.Throwable -> L21
            r4 = 0
            r5 = 3
            r3.transact(r5, r0, r4, r1)     // Catch: java.lang.Throwable -> L21
            r0.recycle()
            return
        L21:
            r3 = move-exception
            r0.recycle()
            throw r3
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
            r0 = this;
            android.os.IBinder r0 = r0.f18295f
            return r0
    }

    @Override // Rf.y
    public final void c2(android.os.Bundle r4, Mf.n r5) throws android.os.RemoteException {
            r3 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            java.lang.String r1 = "com.google.android.play.core.integrity.protocol.IExpressIntegrityService"
            r0.writeInterfaceToken(r1)
            int r1 = Rf.t.f18292a
            r1 = 1
            r0.writeInt(r1)
            r2 = 0
            r4.writeToParcel(r0, r2)
            r0.writeStrongBinder(r5)
            android.os.IBinder r3 = r3.f18295f     // Catch: java.lang.Throwable -> L21
            r4 = 0
            r5 = 2
            r3.transact(r5, r0, r4, r1)     // Catch: java.lang.Throwable -> L21
            r0.recycle()
            return
        L21:
            r3 = move-exception
            r0.recycle()
            throw r3
    }
}
