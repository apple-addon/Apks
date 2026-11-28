package p490Xd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Xd.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class C7814g extends AbstractC21206a {
    public static final Parcelable.Creator<C7814g> CREATOR = new C7827t();

    /* JADX INFO: renamed from: a */
    public final String f26706a;

    /* JADX INFO: renamed from: b */
    public final String f26707b;

    public C7814g(String str, String str2) {
        C20856m.m27428i(str, "Account identifier cannot be null");
        String strTrim = str.trim();
        C20856m.m27425f(strTrim, "Account identifier cannot be empty");
        this.f26706a = strTrim;
        C20856m.m27424e(str2);
        this.f26707b = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7814g)) {
            return false;
        }
        C7814g c7814g = (C7814g) obj;
        return C20854l.m27418a(this.f26706a, c7814g.f26706a) && C20854l.m27418a(this.f26707b, c7814g.f26707b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26706a, this.f26707b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 1, this.f26706a);
        C17167h0.m21491s(parcel, 2, this.f26707b);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
