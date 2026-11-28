package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9990g extends AbstractC21206a {
    public static final Parcelable.Creator<C9990g> CREATOR = new C10012v();

    /* JADX INFO: renamed from: a */
    public final String f36553a;

    /* JADX INFO: renamed from: b */
    public final String f36554b;

    public C9990g(String str, String str2) {
        this.f36553a = str;
        this.f36554b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9990g)) {
            return false;
        }
        C9990g c9990g = (C9990g) obj;
        return C20854l.m27418a(this.f36553a, c9990g.f36553a) && C20854l.m27418a(this.f36554b, c9990g.f36554b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36553a, this.f36554b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 1, this.f36553a);
        C17167h0.m21491s(parcel, 2, this.f36554b);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
