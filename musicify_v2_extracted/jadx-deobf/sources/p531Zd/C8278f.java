package p531Zd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.SignInAccount;
import p799oe.C21207b;

/* JADX INFO: renamed from: Zd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8278f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = "";
        GoogleSignInAccount googleSignInAccount = null;
        String strM27991g2 = "";
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 4) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 == 7) {
                googleSignInAccount = (GoogleSignInAccount) C21207b.m27990f(parcel, i10, GoogleSignInAccount.CREATOR);
            } else if (c10 != '\b') {
                C21207b.m28005u(parcel, i10);
            } else {
                strM27991g2 = C21207b.m27991g(parcel, i10);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new SignInAccount(strM27991g, googleSignInAccount, strM27991g2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SignInAccount[i10];
    }
}
