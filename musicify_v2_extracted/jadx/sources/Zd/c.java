package Zd;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        Uri uri = null;
        String strG5 = null;
        String strG6 = null;
        ArrayList arrayListJ = null;
        String strG7 = null;
        String strG8 = null;
        long jS = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = p304oe.b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = p304oe.b.g(parcel, i10);
                    break;
                case 4:
                    strG3 = p304oe.b.g(parcel, i10);
                    break;
                case 5:
                    strG4 = p304oe.b.g(parcel, i10);
                    break;
                case 6:
                    uri = (Uri) p304oe.b.f(parcel, i10, Uri.CREATOR);
                    break;
                case 7:
                    strG5 = p304oe.b.g(parcel, i10);
                    break;
                case '\b':
                    jS = p304oe.b.s(parcel, i10);
                    break;
                case '\t':
                    strG6 = p304oe.b.g(parcel, i10);
                    break;
                case '\n':
                    arrayListJ = p304oe.b.j(parcel, i10, Scope.CREATOR);
                    break;
                case 11:
                    strG7 = p304oe.b.g(parcel, i10);
                    break;
                case '\f':
                    strG8 = p304oe.b.g(parcel, i10);
                    break;
                default:
                    p304oe.b.u(parcel, i10);
                    break;
            }
        }
        p304oe.b.k(parcel, iV);
        return new GoogleSignInAccount(strG, strG2, strG3, strG4, uri, strG5, jS, strG6, arrayListJ, strG7, strG8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInAccount[i10];
    }
}
