package ne;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p799oe.C21207b;

/* JADX INFO: renamed from: ne.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20811E implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        Account account = null;
        int iM28001q = 0;
        int iM28001q2 = 0;
        GoogleSignInAccount googleSignInAccount = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iM28001q = C21207b.m28001q(parcel, i10);
            } else if (c10 == 2) {
                account = (Account) C21207b.m27990f(parcel, i10, Account.CREATOR);
            } else if (c10 == 3) {
                iM28001q2 = C21207b.m28001q(parcel, i10);
            } else if (c10 != 4) {
                C21207b.m28005u(parcel, i10);
            } else {
                googleSignInAccount = (GoogleSignInAccount) C21207b.m27990f(parcel, i10, GoogleSignInAccount.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C20810D(iM28001q, account, iM28001q2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C20810D[i10];
    }
}
