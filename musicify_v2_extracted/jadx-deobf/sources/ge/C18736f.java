package ge;

import android.os.Parcel;
import android.os.Parcelable;
import be.C10015y;
import be.C9984d;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import java.util.Locale;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ge.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18736f extends AbstractC21206a {
    public static final Parcelable.Creator<C18736f> CREATOR = new C18737g();

    /* JADX INFO: renamed from: a */
    public final double f60342a;

    /* JADX INFO: renamed from: b */
    public final boolean f60343b;

    /* JADX INFO: renamed from: c */
    public final int f60344c;

    /* JADX INFO: renamed from: d */
    public final C9984d f60345d;

    /* JADX INFO: renamed from: e */
    public final int f60346e;

    /* JADX INFO: renamed from: f */
    public final C10015y f60347f;

    /* JADX INFO: renamed from: g */
    public final double f60348g;

    public C18736f() {
        this(Double.NaN, false, -1, null, -1, null, Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C18736f)) {
            return false;
        }
        C18736f c18736f = (C18736f) obj;
        if (this.f60342a == c18736f.f60342a && this.f60343b == c18736f.f60343b && this.f60344c == c18736f.f60344c && C18731a.m24853d(this.f60345d, c18736f.f60345d) && this.f60346e == c18736f.f60346e) {
            C10015y c10015y = this.f60347f;
            if (C18731a.m24853d(c10015y, c10015y) && this.f60348g == c18736f.f60348g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.f60342a), Boolean.valueOf(this.f60343b), Integer.valueOf(this.f60344c), this.f60345d, Integer.valueOf(this.f60346e), this.f60347f, Double.valueOf(this.f60348g)});
    }

    public final String toString() {
        return String.format(Locale.ROOT, "volume=%f", Double.valueOf(this.f60342a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 8);
        parcel.writeDouble(this.f60342a);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f60343b ? 1 : 0);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f60344c);
        C17167h0.m21490r(parcel, 5, this.f60345d, i10);
        C17167h0.m21495w(parcel, 6, 4);
        parcel.writeInt(this.f60346e);
        C17167h0.m21490r(parcel, 7, this.f60347f, i10);
        C17167h0.m21495w(parcel, 8, 8);
        parcel.writeDouble(this.f60348g);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C18736f(double d10, boolean z10, int i10, C9984d c9984d, int i11, C10015y c10015y, double d11) {
        this.f60342a = d10;
        this.f60343b = z10;
        this.f60344c = i10;
        this.f60345d = c9984d;
        this.f60346e = i11;
        this.f60347f = c10015y;
        this.f60348g = d11;
    }
}
