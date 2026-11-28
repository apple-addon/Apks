package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p304oe.a;

/* JADX INFO: renamed from: be.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3118g extends a {
    public static final Parcelable.Creator<C3118g> CREATOR = new C3132v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35996b;

    public C3118g(String str, String str2) {
        this.f35995a = str;
        this.f35996b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3118g)) {
            return false;
        }
        C3118g c3118g = (C3118g) obj;
        return C5537l.a(this.f35995a, c3118g.f35995a) && C5537l.a(this.f35996b, c3118g.f35996b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f35995a, this.f35996b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 1, this.f35995a);
        C4609h0.s(parcel, 2, this.f35996b);
        C4609h0.y(parcel, iX);
    }
}
