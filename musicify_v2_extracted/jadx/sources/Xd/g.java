package Xd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class g extends p304oe.a {
    public static final Parcelable.Creator<g> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26354b;

    public g(String str, String str2) {
        C5538m.i(str, "Account identifier cannot be null");
        String strTrim = str.trim();
        C5538m.f(strTrim, "Account identifier cannot be empty");
        this.f26353a = strTrim;
        C5538m.e(str2);
        this.f26354b = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return C5537l.a(this.f26353a, gVar.f26353a) && C5537l.a(this.f26354b, gVar.f26354b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26353a, this.f26354b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 1, this.f26353a);
        C4609h0.s(parcel, 2, this.f26354b);
        C4609h0.y(parcel, iX);
    }
}
