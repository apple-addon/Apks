package p283ne;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.internal.measurement.C4609h0;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends a {
    public static final Parcelable.Creator<D> CREATOR = new E();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Account f65902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GoogleSignInAccount f65904d;

    public D(int i10, Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this.f65901a = i10;
        this.f65902b = account;
        this.f65903c = i11;
        this.f65904d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f65901a);
        C4609h0.r(parcel, 2, this.f65902b, i10);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f65903c);
        C4609h0.r(parcel, 4, this.f65904d, i10);
        C4609h0.y(parcel, iX);
    }
}
