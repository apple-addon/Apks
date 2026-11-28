package p146ge;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import java.util.Locale;
import p038be.C3115d;
import p038be.C3135y;
import p304oe.a;

/* JADX INFO: renamed from: ge.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4997f extends a {
    public static final Parcelable.Creator<C4997f> CREATOR = new C4998g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f58784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f58786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3115d f58787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f58788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3135y f58789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f58790g;

    public C4997f() {
        this(Double.NaN, false, -1, null, -1, null, Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4997f)) {
            return false;
        }
        C4997f c4997f = (C4997f) obj;
        if (this.f58784a == c4997f.f58784a && this.f58785b == c4997f.f58785b && this.f58786c == c4997f.f58786c && C4992a.d(this.f58787d, c4997f.f58787d) && this.f58788e == c4997f.f58788e) {
            C3135y c3135y = this.f58789f;
            if (C4992a.d(c3135y, c3135y) && this.f58790g == c4997f.f58790g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.f58784a), Boolean.valueOf(this.f58785b), Integer.valueOf(this.f58786c), this.f58787d, Integer.valueOf(this.f58788e), this.f58789f, Double.valueOf(this.f58790g)});
    }

    public final String toString() {
        return String.format(Locale.ROOT, "volume=%f", Double.valueOf(this.f58784a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 8);
        parcel.writeDouble(this.f58784a);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f58785b ? 1 : 0);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f58786c);
        C4609h0.r(parcel, 5, this.f58787d, i10);
        C4609h0.w(parcel, 6, 4);
        parcel.writeInt(this.f58788e);
        C4609h0.r(parcel, 7, this.f58789f, i10);
        C4609h0.w(parcel, 8, 8);
        parcel.writeDouble(this.f58790g);
        C4609h0.y(parcel, iX);
    }

    public C4997f(double d10, boolean z10, int i10, C3115d c3115d, int i11, C3135y c3135y, double d11) {
        this.f58784a = d10;
        this.f58785b = z10;
        this.f58786c = i10;
        this.f58787d = c3115d;
        this.f58788e = i11;
        this.f58789f = c3135y;
        this.f58790g = d11;
    }
}
