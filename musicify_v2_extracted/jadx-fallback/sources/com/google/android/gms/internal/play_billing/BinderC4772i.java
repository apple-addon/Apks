package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BinderC4772i extends android.os.Binder implements android.os.IInterface {
    public BinderC4772i(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.attachInterface(r0, r1)
            return
    }

    public static void A(android.os.Parcel r2) {
            int r0 = com.google.android.gms.internal.play_billing.C4776j.f54114a
            int r2 = r2.dataAvail()
            if (r2 > 0) goto L9
            return
        L9:
            android.os.BadParcelableException r0 = new android.os.BadParcelableException
            java.lang.String r1 = "Parcel data not fully consumed, unread size: "
            java.lang.String r2 = F9.c.a(r2, r1)
            r0.<init>(r2)
            throw r0
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
            r0 = this;
            return r0
    }

    @Override // android.os.Binder
    public final boolean onTransact(int r2, android.os.Parcel r3, android.os.Parcel r4, int r5) throws android.os.RemoteException {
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
