package p283ne;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        Account account = null;
        int iQ = 0;
        int iQ2 = 0;
        GoogleSignInAccount googleSignInAccount = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = b.q(parcel, i10);
            } else if (c10 == 2) {
                account = (Account) b.f(parcel, i10, Account.CREATOR);
            } else if (c10 == 3) {
                iQ2 = b.q(parcel, i10);
            } else if (c10 != 4) {
                b.u(parcel, i10);
            } else {
                googleSignInAccount = (GoogleSignInAccount) b.f(parcel, i10, GoogleSignInAccount.CREATOR);
            }
        }
        b.k(parcel, iV);
        return new D(iQ, account, iQ2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new D[i10];
    }
}
