package Me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class b extends android.os.Binder implements android.os.IInterface {
    public b(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.attachInterface(r0, r1)
            return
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
            if (r2 <= r0) goto Ld
            boolean r4 = super.onTransact(r2, r3, r4, r5)
            if (r4 == 0) goto L14
            r1 = 1
            return r1
        Ld:
            java.lang.String r4 = r1.getInterfaceDescriptor()
            r3.enforceInterface(r4)
        L14:
            boolean r1 = r1.s(r3, r2)
            return r1
    }

    public boolean s(android.os.Parcel r1, int r2) throws android.os.RemoteException {
            r0 = this;
            r0 = 0
            throw r0
    }
}
