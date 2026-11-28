package com.google.android.gms.auth.api.signin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SignInAccount extends p304oe.a implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.signin.SignInAccount> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @java.lang.Deprecated
    public final java.lang.String f52730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.GoogleSignInAccount f52731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @java.lang.Deprecated
    public final java.lang.String f52732c;

    static {
            Zd.f r0 = new Zd.f
            r0.<init>()
            com.google.android.gms.auth.api.signin.SignInAccount.CREATOR = r0
            return
    }

    public SignInAccount(java.lang.String r1, com.google.android.gms.auth.api.signin.GoogleSignInAccount r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f52731b = r2
            java.lang.String r2 = "8.3 and 8.4 SDKs require non-null email"
            p283ne.C5538m.f(r1, r2)
            r0.f52730a = r1
            java.lang.String r1 = "8.3 and 8.4 SDKs require non-null userId"
            p283ne.C5538m.f(r3, r1)
            r0.f52732c = r3
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 4
            java.lang.String r2 = r3.f52730a
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r2)
            r1 = 7
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r2 = r3.f52731b
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r2, r5)
            r5 = 8
            java.lang.String r3 = r3.f52732c
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r5, r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
