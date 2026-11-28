package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends Le.C1638a implements Le.h {
    @Override // Le.h
    public final void A1(Le.s r3) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            java.lang.String r1 = r2.f11694g
            r0.writeInterfaceToken(r1)
            int r1 = Le.u.f11720a
            r1 = 1
            r0.writeInt(r1)
            r1 = 0
            r3.writeToParcel(r0, r1)
            r3 = 59
            r2.A(r0, r3)
            return
    }

    @Override // Le.h
    public final void U0(Le.z r3) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            java.lang.String r1 = r2.f11694g
            r0.writeInterfaceToken(r1)
            int r1 = Le.u.f11720a
            r1 = 1
            r0.writeInt(r1)
            r1 = 0
            r3.writeToParcel(r0, r1)
            r3 = 75
            r2.A(r0, r3)
            return
    }

    @Override // Le.h
    public final android.location.Location l() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            java.lang.String r1 = r2.f11694g
            r0.writeInterfaceToken(r1)
            r1 = 7
            android.os.Parcel r2 = r2.s(r0, r1)
            android.os.Parcelable$Creator r0 = android.location.Location.CREATOR
            android.os.Parcelable r0 = Le.u.a(r2, r0)
            android.location.Location r0 = (android.location.Location) r0
            r2.recycle()
            return r0
    }

    @Override // Le.h
    public final android.location.Location w0(java.lang.String r3) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = android.os.Parcel.obtain()
            java.lang.String r1 = r2.f11694g
            r0.writeInterfaceToken(r1)
            r0.writeString(r3)
            r3 = 80
            android.os.Parcel r2 = r2.s(r0, r3)
            android.os.Parcelable$Creator r3 = android.location.Location.CREATOR
            android.os.Parcelable r3 = Le.u.a(r2, r3)
            android.location.Location r3 = (android.location.Location) r3
            r2.recycle()
            return r3
    }
}
