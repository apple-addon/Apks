package Zd;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        ArrayList arrayListJ = null;
        ArrayList arrayListJ2 = null;
        Account account = null;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        int iQ = 0;
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iQ = p304oe.b.q(parcel, i10);
                    break;
                case 2:
                    arrayListJ2 = p304oe.b.j(parcel, i10, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) p304oe.b.f(parcel, i10, Account.CREATOR);
                    break;
                case 4:
                    zL = p304oe.b.l(parcel, i10);
                    break;
                case 5:
                    zL2 = p304oe.b.l(parcel, i10);
                    break;
                case 6:
                    zL3 = p304oe.b.l(parcel, i10);
                    break;
                case 7:
                    strG = p304oe.b.g(parcel, i10);
                    break;
                case '\b':
                    strG2 = p304oe.b.g(parcel, i10);
                    break;
                case '\t':
                    arrayListJ = p304oe.b.j(parcel, i10, p016ae.a.CREATOR);
                    break;
                case '\n':
                    strG3 = p304oe.b.g(parcel, i10);
                    break;
                default:
                    p304oe.b.u(parcel, i10);
                    break;
            }
        }
        p304oe.b.k(parcel, iV);
        return new GoogleSignInOptions(iQ, arrayListJ2, account, zL, zL2, zL3, strG, strG2, GoogleSignInOptions.b0(arrayListJ), strG3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInOptions[i10];
    }
}
