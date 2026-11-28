package ne;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ne.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20810D extends AbstractC21206a {
    public static final Parcelable.Creator<C20810D> CREATOR = new C20811E();

    /* JADX INFO: renamed from: a */
    public final int f67557a;

    /* JADX INFO: renamed from: b */
    public final Account f67558b;

    /* JADX INFO: renamed from: c */
    public final int f67559c;

    /* JADX INFO: renamed from: d */
    public final GoogleSignInAccount f67560d;

    public C20810D(int i10, Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this.f67557a = i10;
        this.f67558b = account;
        this.f67559c = i11;
        this.f67560d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f67557a);
        C17167h0.m21490r(parcel, 2, this.f67558b, i10);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f67559c);
        C17167h0.m21490r(parcel, 4, this.f67560d, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
