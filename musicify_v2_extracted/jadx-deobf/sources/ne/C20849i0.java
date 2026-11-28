package ne;

import android.accounts.Account;
import android.os.Parcel;
import android.os.RemoteException;
import p185Ie.C2382a;
import p185Ie.C2391j;

/* JADX INFO: renamed from: ne.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20849i0 extends C2382a implements InterfaceC20848i {
    @Override // ne.InterfaceC20848i
    /* JADX INFO: renamed from: b */
    public final Account mo27417b() throws RemoteException {
        Parcel parcelM3751s = m3751s(m3750A(), 2);
        Account account = (Account) C2391j.m3762a(parcelM3751s, Account.CREATOR);
        parcelM3751s.recycle();
        return account;
    }
}
