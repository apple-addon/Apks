package com.google.android.gms.auth.api.signin.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SignInConfiguration extends p304oe.a implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.signin.internal.SignInConfiguration> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f52733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.GoogleSignInOptions f52734b;

    static {
            ae.t r0 = new ae.t
            r0.<init>()
            com.google.android.gms.auth.api.signin.internal.SignInConfiguration.CREATOR = r0
            return
    }

    public SignInConfiguration(java.lang.String r1, com.google.android.gms.auth.api.signin.GoogleSignInOptions r2) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.e(r1)
            r0.f52733a = r1
            r0.f52734b = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof com.google.android.gms.auth.api.signin.internal.SignInConfiguration
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.google.android.gms.auth.api.signin.internal.SignInConfiguration r4 = (com.google.android.gms.auth.api.signin.internal.SignInConfiguration) r4
            java.lang.String r0 = r4.f52733a
            java.lang.String r2 = r3.f52733a
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L24
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r4 = r4.f52734b
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r3 = r3.f52734b
            if (r3 != 0) goto L1b
            if (r4 != 0) goto L24
            goto L22
        L1b:
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L22
            goto L24
        L22:
            r3 = 1
            return r3
        L24:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            r0 = 1
            int r0 = r0 * 31
            r1 = 0
            java.lang.String r2 = r3.f52733a
            if (r2 != 0) goto La
            r2 = r1
            goto Le
        La:
            int r2 = r2.hashCode()
        Le:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r3 = r3.f52734b
            if (r3 != 0) goto L16
            goto L1a
        L16:
            int r1 = r3.hashCode()
        L1a:
            int r0 = r0 + r1
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 2
            java.lang.String r2 = r3.f52733a
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r2)
            r1 = 5
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r3 = r3.f52734b
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r3, r5)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
