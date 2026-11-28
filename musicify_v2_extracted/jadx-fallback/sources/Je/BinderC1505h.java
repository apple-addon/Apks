package Je;

/* JADX INFO: renamed from: Je.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BinderC1505h extends android.os.Binder implements android.os.IInterface {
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
            Je.W r2 = (Je.W) r2
            if (r3 != r1) goto L59
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Status> r3 = com.google.android.gms.common.api.Status.CREATOR
            int r5 = Je.C1513p.f9361a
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
            android.os.Parcelable$Creator r5 = android.app.PendingIntent.CREATOR
            int r0 = r4.readInt()
            if (r0 != 0) goto L36
            goto L3d
        L36:
            java.lang.Object r5 = r5.createFromParcel(r4)
            r6 = r5
            android.os.Parcelable r6 = (android.os.Parcelable) r6
        L3d:
            android.app.PendingIntent r6 = (android.app.PendingIntent) r6
            int r4 = r4.dataAvail()
            if (r4 > 0) goto L4d
            ye.b r2 = (p499ye.b) r2
            Ve.l r2 = r2.f85260f
            C3.C0984b.m(r3, r6, r2)
            return r1
        L4d:
            android.os.BadParcelableException r2 = new android.os.BadParcelableException
            java.lang.String r3 = "Parcel data not fully consumed, unread size: "
            java.lang.String r3 = F9.c.a(r4, r3)
            r2.<init>(r3)
            throw r2
        L59:
            r2 = 0
            return r2
    }
}
