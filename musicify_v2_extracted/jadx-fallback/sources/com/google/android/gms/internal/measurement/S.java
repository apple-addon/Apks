package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class S implements android.os.IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.os.IBinder f53593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f53594g;

    public S(android.os.IBinder r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f53593f = r1
            r0.f53594g = r2
            return
    }

    public final android.os.Parcel A(android.os.Parcel r3, int r4) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            android.os.IBinder r2 = r2.f53593f     // Catch: java.lang.Throwable -> L11 java.lang.RuntimeException -> L13
            r1 = 0
            r2.transact(r4, r3, r0, r1)     // Catch: java.lang.Throwable -> L11 java.lang.RuntimeException -> L13
            r0.readException()     // Catch: java.lang.Throwable -> L11 java.lang.RuntimeException -> L13
            r3.recycle()
            return r0
        L11:
            r2 = move-exception
            goto L18
        L13:
            r2 = move-exception
            r0.recycle()     // Catch: java.lang.Throwable -> L11
            throw r2     // Catch: java.lang.Throwable -> L11
        L18:
            r3.recycle()
            throw r2
    }

    public final void M3(android.os.Parcel r4) throws android.os.RemoteException {
            r3 = this;
            android.os.IBinder r3 = r3.f53593f     // Catch: java.lang.Throwable -> Lc
            r0 = 1
            r1 = 2
            r2 = 0
            r3.transact(r1, r4, r2, r0)     // Catch: java.lang.Throwable -> Lc
            r4.recycle()
            return
        Lc:
            r3 = move-exception
            r4.recycle()
            throw r3
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
            r0 = this;
            android.os.IBinder r0 = r0.f53593f
            return r0
    }

    public final void j1(android.os.Parcel r3, int r4) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            android.os.IBinder r2 = r2.f53593f     // Catch: java.lang.Throwable -> L14
            r1 = 0
            r2.transact(r4, r3, r0, r1)     // Catch: java.lang.Throwable -> L14
            r0.readException()     // Catch: java.lang.Throwable -> L14
            r3.recycle()
            r0.recycle()
            return
        L14:
            r2 = move-exception
            r3.recycle()
            r0.recycle()
            throw r2
    }

    public final android.os.Parcel s() {
            r1 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            java.lang.String r1 = r1.f53594g
            r0.writeInterfaceToken(r1)
            return r0
    }
}
