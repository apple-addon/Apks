package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ne.C20856m;
import p531Zd.C8278f;
import p799oe.AbstractC21206a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SignInAccount extends AbstractC21206a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new C8278f();

    /* JADX INFO: renamed from: a */
    @Deprecated
    public final String f54162a;

    /* JADX INFO: renamed from: b */
    public final GoogleSignInAccount f54163b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public final String f54164c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f54163b = googleSignInAccount;
        C20856m.m27425f(str, "8.3 and 8.4 SDKs require non-null email");
        this.f54162a = str;
        C20856m.m27425f(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.f54164c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 4, this.f54162a);
        C17167h0.m21490r(parcel, 7, this.f54163b, i10);
        C17167h0.m21491s(parcel, 8, this.f54164c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
