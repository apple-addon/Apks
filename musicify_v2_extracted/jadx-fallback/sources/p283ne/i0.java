package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends Ie.a implements p283ne.InterfaceC5534i {
    @Override // p283ne.InterfaceC5534i
    public final android.accounts.Account b() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.A()
            r1 = 2
            android.os.Parcel r2 = r2.s(r0, r1)
            android.os.Parcelable$Creator r0 = android.accounts.Account.CREATOR
            android.os.Parcelable r0 = Ie.j.a(r2, r0)
            android.accounts.Account r0 = (android.accounts.Account) r0
            r2.recycle()
            return r0
    }
}
