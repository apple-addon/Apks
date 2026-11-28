package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4768h implements android.os.IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.os.IBinder f54107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f54108g;

    public C4768h(android.os.IBinder r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f54107f = r1
            r0.f54108g = r2
            return
    }

    public final android.os.Parcel A(android.os.Parcel r3, int r4) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            android.os.IBinder r2 = r2.f54107f     // Catch: java.lang.Throwable -> L11 java.lang.RuntimeException -> L13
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

    public final void M3(android.os.Parcel r3, int r4) throws android.os.RemoteException {
            r2 = this;
            android.os.IBinder r2 = r2.f54107f     // Catch: java.lang.Throwable -> Lb
            r0 = 0
            r1 = 1
            r2.transact(r4, r3, r0, r1)     // Catch: java.lang.Throwable -> Lb
            r3.recycle()
            return
        Lb:
            r2 = move-exception
            r3.recycle()
            throw r2
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
            r0 = this;
            android.os.IBinder r0 = r0.f54107f
            return r0
    }

    public final void j1(android.os.Parcel r3, int r4) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            android.os.IBinder r2 = r2.f54107f     // Catch: java.lang.Throwable -> L14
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
            java.lang.String r1 = r1.f54108g
            r0.writeInterfaceToken(r1)
            return r0
    }
}
