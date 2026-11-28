package p247Le;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Collections;
import java.util.List;
import ne.C20836c;
import ne.C20854l;
import p118F9.C1365k;
import p134G4.C1505A;
import p329Pe.C4613A;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Le.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3527x extends AbstractC21206a {

    /* JADX INFO: renamed from: a */
    public final C4613A f11862a;

    /* JADX INFO: renamed from: b */
    public final List<C20836c> f11863b;

    /* JADX INFO: renamed from: c */
    public final String f11864c;

    /* JADX INFO: renamed from: d */
    @VisibleForTesting
    public static final List<C20836c> f11860d = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: e */
    public static final C4613A f11861e = new C4613A();
    public static final Parcelable.Creator<C3527x> CREATOR = new C3528y();

    public C3527x(C4613A c4613a, List<C20836c> list, String str) {
        this.f11862a = c4613a;
        this.f11863b = list;
        this.f11864c = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3527x)) {
            return false;
        }
        C3527x c3527x = (C3527x) obj;
        return C20854l.m27418a(this.f11862a, c3527x.f11862a) && C20854l.m27418a(this.f11863b, c3527x.f11863b) && C20854l.m27418a(this.f11864c, c3527x.f11864c);
    }

    public final int hashCode() {
        return this.f11862a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f11862a);
        String strValueOf2 = String.valueOf(this.f11863b);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        String str = this.f11864c;
        StringBuilder sb2 = new StringBuilder(length + 77 + length2 + String.valueOf(str).length());
        C1505A.m2596c(sb2, "DeviceOrientationRequestInternal{deviceOrientationRequest=", strValueOf, ", clients=", strValueOf2);
        return C1365k.m2299c(sb2, ", tag='", str, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 1, this.f11862a, i10);
        C17167h0.m21494v(parcel, 2, this.f11863b);
        C17167h0.m21491s(parcel, 3, this.f11864c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
