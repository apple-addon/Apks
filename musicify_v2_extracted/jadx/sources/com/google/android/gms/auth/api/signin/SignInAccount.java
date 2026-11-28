package com.google.android.gms.auth.api.signin;

import Zd.f;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p283ne.C5538m;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SignInAccount extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public final String f52730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GoogleSignInAccount f52731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final String f52732c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f52731b = googleSignInAccount;
        C5538m.f(str, "8.3 and 8.4 SDKs require non-null email");
        this.f52730a = str;
        C5538m.f(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.f52732c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 4, this.f52730a);
        C4609h0.r(parcel, 7, this.f52731b, i10);
        C4609h0.s(parcel, 8, this.f52732c);
        C4609h0.y(parcel, iX);
    }
}
