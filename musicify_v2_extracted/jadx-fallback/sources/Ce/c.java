package Ce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Ce.a implements Ce.e {
    @Override // Ce.e
    public final java.lang.String c() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            java.lang.String r1 = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService"
            r0.writeInterfaceToken(r1)
            r1 = 1
            android.os.Parcel r2 = r2.s(r0, r1)
            java.lang.String r0 = r2.readString()
            r2.recycle()
            return r0
    }

    @Override // Ce.e
    public final boolean d() throws android.os.RemoteException {
            r3 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            java.lang.String r1 = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService"
            r0.writeInterfaceToken(r1)
            int r1 = Ce.b.f2132a
            r1 = 1
            r0.writeInt(r1)
            r2 = 2
            android.os.Parcel r3 = r3.s(r0, r2)
            int r0 = r3.readInt()
            if (r0 == 0) goto L1b
            goto L1c
        L1b:
            r1 = 0
        L1c:
            r3.recycle()
            return r1
    }
}
