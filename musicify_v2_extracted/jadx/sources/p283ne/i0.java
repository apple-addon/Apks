package p283ne;

import Ie.a;
import Ie.j;
import android.accounts.Account;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends a implements InterfaceC5534i {
    @Override // p283ne.InterfaceC5534i
    public final Account b() throws RemoteException {
        Parcel parcelS = s(A(), 2);
        Account account = (Account) j.a(parcelS, Account.CREATOR);
        parcelS.recycle();
        return account;
    }
}
