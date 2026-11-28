package Le;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Collections;
import java.util.List;
import p283ne.C5528c;
import p283ne.C5537l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends p304oe.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pe.A f11726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<C5528c> f11727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    public static final List<C5528c> f11724d = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pe.A f11725e = new Pe.A();
    public static final Parcelable.Creator<x> CREATOR = new y();

    public x(Pe.A a10, List<C5528c> list, String str) {
        this.f11726a = a10;
        this.f11727b = list;
        this.f11728c = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return C5537l.a(this.f11726a, xVar.f11726a) && C5537l.a(this.f11727b, xVar.f11727b) && C5537l.a(this.f11728c, xVar.f11728c);
    }

    public final int hashCode() {
        return this.f11726a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f11726a);
        String strValueOf2 = String.valueOf(this.f11727b);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        String str = this.f11728c;
        StringBuilder sb2 = new StringBuilder(length + 77 + length2 + String.valueOf(str).length());
        G4.A.c(sb2, "DeviceOrientationRequestInternal{deviceOrientationRequest=", strValueOf, ", clients=", strValueOf2);
        return F9.k.c(sb2, ", tag='", str, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 1, this.f11726a, i10);
        C4609h0.v(parcel, 2, this.f11727b);
        C4609h0.s(parcel, 3, this.f11728c);
        C4609h0.y(parcel, iX);
    }
}
