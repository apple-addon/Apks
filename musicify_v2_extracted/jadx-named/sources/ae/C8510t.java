package ae;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import p799oe.C21207b;

/* JADX INFO: renamed from: ae.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8510t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        String strM27991g = null;
        GoogleSignInOptions googleSignInOptions = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strM27991g = C21207b.m27991g(parcel, i10);
            } else if (c10 != 5) {
                C21207b.m28005u(parcel, i10);
            } else {
                googleSignInOptions = (GoogleSignInOptions) C21207b.m27990f(parcel, i10, GoogleSignInOptions.CREATOR);
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new SignInConfiguration(strM27991g, googleSignInOptions);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SignInConfiguration[i10];
    }
}
