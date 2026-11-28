package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class V extends android.os.Binder implements android.os.IInterface {
    public V(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.attachInterface(r0, r1)
            return
    }

    @Override // android.os.IInterface
    public android.os.IBinder asBinder() {
            r0 = this;
            return r0
    }

    @Override // android.os.Binder
    public boolean onTransact(int r2, android.os.Parcel r3, android.os.Parcel r4, int r5) throws android.os.RemoteException {
            r1 = this;
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            if (r2 <= r0) goto La
            boolean r5 = super.onTransact(r2, r3, r4, r5)
            goto L12
        La:
            java.lang.String r5 = r1.getInterfaceDescriptor()
            r3.enforceInterface(r5)
            r5 = 0
        L12:
            if (r5 == 0) goto L16
            r1 = 1
            return r1
        L16:
            boolean r1 = r1.s(r2, r3, r4)
            return r1
    }

    public boolean s(int r1, android.os.Parcel r2, android.os.Parcel r3) throws android.os.RemoteException {
            r0 = this;
            r0 = 0
            throw r0
    }
}
