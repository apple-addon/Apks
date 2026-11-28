package com.google.android.gms.auth.api.signin.internal;

import ae.C8510t;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SignInConfiguration extends AbstractC21206a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new C8510t();

    /* JADX INFO: renamed from: a */
    public final String f54165a;

    /* JADX INFO: renamed from: b */
    public final GoogleSignInOptions f54166b;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        C20856m.m27424e(str);
        this.f54165a = str;
        this.f54166b = googleSignInOptions;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.f54165a.equals(signInConfiguration.f54165a)) {
            GoogleSignInOptions googleSignInOptions = signInConfiguration.f54166b;
            GoogleSignInOptions googleSignInOptions2 = this.f54166b;
            if (googleSignInOptions2 == null) {
                if (googleSignInOptions == null) {
                    return true;
                }
            } else if (googleSignInOptions2.equals(googleSignInOptions)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = 1 * 31;
        String str = this.f54165a;
        int iHashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        GoogleSignInOptions googleSignInOptions = this.f54166b;
        return iHashCode + (googleSignInOptions != null ? googleSignInOptions.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f54165a);
        C17167h0.m21490r(parcel, 5, this.f54166b, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
