package Zd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.SignInAccount;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        String strG = "";
        GoogleSignInAccount googleSignInAccount = null;
        String strG2 = "";
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 4) {
                strG = p304oe.b.g(parcel, i10);
            } else if (c10 == 7) {
                googleSignInAccount = (GoogleSignInAccount) p304oe.b.f(parcel, i10, GoogleSignInAccount.CREATOR);
            } else if (c10 != '\b') {
                p304oe.b.u(parcel, i10);
            } else {
                strG2 = p304oe.b.g(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new SignInAccount(strG, googleSignInAccount, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SignInAccount[i10];
    }
}
