package p016ae;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import p304oe.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = b.v(parcel);
        String strG = null;
        GoogleSignInOptions googleSignInOptions = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strG = b.g(parcel, i10);
            } else if (c10 != 5) {
                b.u(parcel, i10);
            } else {
                googleSignInOptions = (GoogleSignInOptions) b.f(parcel, i10, GoogleSignInOptions.CREATOR);
            }
        }
        b.k(parcel, iV);
        return new SignInConfiguration(strG, googleSignInOptions);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SignInConfiguration[i10];
    }
}
