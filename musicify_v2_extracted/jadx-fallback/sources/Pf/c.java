package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Pf.e, android.os.IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.os.IBinder f15433f;

    public c(android.os.IBinder r1) {
            r0 = this;
            r0.<init>()
            r0.f15433f = r1
            return
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
            r0 = this;
            android.os.IBinder r0 = r0.f15433f
            return r0
    }

    @Override // Pf.e
    public final void c3(java.lang.String r3, android.os.Bundle r4, Of.h r5) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            java.lang.String r1 = "com.google.android.play.core.inappreview.protocol.IInAppReviewService"
            r0.writeInterfaceToken(r1)
            r0.writeString(r3)
            int r3 = Pf.b.f15432a
            r3 = 1
            r0.writeInt(r3)
            r1 = 0
            r4.writeToParcel(r0, r1)
            r0.writeStrongBinder(r5)
            android.os.IBinder r2 = r2.f15433f     // Catch: java.lang.Throwable -> L24
            r4 = 0
            r5 = 2
            r2.transact(r5, r0, r4, r3)     // Catch: java.lang.Throwable -> L24
            r0.recycle()
            return
        L24:
            r2 = move-exception
            r0.recycle()
            throw r2
    }
}
