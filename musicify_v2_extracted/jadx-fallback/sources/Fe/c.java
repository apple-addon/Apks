package Fe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c extends android.os.Binder implements android.os.IInterface {
    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
            r0 = this;
            return r0
    }

    @Override // android.os.Binder
    public final boolean onTransact(int r3, android.os.Parcel r4, android.os.Parcel r5, int r6) throws android.os.RemoteException {
            r2 = this;
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = 1
            if (r3 <= r0) goto Ld
            boolean r5 = super.onTransact(r3, r4, r5, r6)
            if (r5 == 0) goto L14
            return r1
        Ld:
            java.lang.String r5 = r2.getInterfaceDescriptor()
            r4.enforceInterface(r5)
        L14:
            Fe.f r2 = (Fe.f) r2
            if (r3 != r1) goto L47
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Status> r3 = com.google.android.gms.common.api.Status.CREATOR
            int r5 = Fe.d.f4400a
            int r5 = r4.readInt()
            r6 = 0
            if (r5 != 0) goto L25
            r3 = r6
            goto L2b
        L25:
            java.lang.Object r3 = r3.createFromParcel(r4)
            android.os.Parcelable r3 = (android.os.Parcelable) r3
        L2b:
            com.google.android.gms.common.api.Status r3 = (com.google.android.gms.common.api.Status) r3
            int r4 = r4.dataAvail()
            if (r4 > 0) goto L3b
            Fe.h r2 = (Fe.h) r2
            Ve.l r2 = r2.f4402f
            C3.C0984b.m(r3, r6, r2)
            return r1
        L3b:
            android.os.BadParcelableException r2 = new android.os.BadParcelableException
            java.lang.String r3 = "Parcel data not fully consumed, unread size: "
            java.lang.String r3 = F9.c.a(r4, r3)
            r2.<init>(r3)
            throw r2
        L47:
            r2 = 0
            return r2
    }
}
