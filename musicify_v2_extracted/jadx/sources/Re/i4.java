package Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i4 extends p304oe.a {
    public static final Parcelable.Creator<i4> CREATOR = new m4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f17892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f17894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Double f17895g;

    /* JADX WARN: Illegal instructions before constructor call */
    public i4(l4 l4Var) {
        String str = l4Var.f17983c;
        this(l4Var.f17984d, l4Var.f17985e, str, l4Var.f17982b);
    }

    public final Object a() {
        Long l = this.f17892d;
        if (l != null) {
            return l;
        }
        Double d10 = this.f17895g;
        if (d10 != null) {
            return d10;
        }
        String str = this.f17893e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f17889a);
        C4609h0.s(parcel, 2, this.f17890b);
        C4609h0.w(parcel, 3, 8);
        parcel.writeLong(this.f17891c);
        Long l = this.f17892d;
        if (l != null) {
            C4609h0.w(parcel, 4, 8);
            parcel.writeLong(l.longValue());
        }
        C4609h0.s(parcel, 6, this.f17893e);
        C4609h0.s(parcel, 7, this.f17894f);
        Double d10 = this.f17895g;
        if (d10 != null) {
            C4609h0.w(parcel, 8, 8);
            parcel.writeDouble(d10.doubleValue());
        }
        C4609h0.y(parcel, iX);
    }

    public i4(long j10, Object obj, String str, String str2) {
        C5538m.e(str);
        this.f17889a = 2;
        this.f17890b = str;
        this.f17891c = j10;
        this.f17894f = str2;
        if (obj == null) {
            this.f17892d = null;
            this.f17895g = null;
            this.f17893e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f17892d = (Long) obj;
            this.f17895g = null;
            this.f17893e = null;
        } else if (obj instanceof String) {
            this.f17892d = null;
            this.f17895g = null;
            this.f17893e = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("User attribute given of un-supported type");
            }
            this.f17892d = null;
            this.f17895g = (Double) obj;
            this.f17893e = null;
        }
    }

    public i4(int i10, String str, long j10, Long l, Float f10, String str2, String str3, Double d10) {
        this.f17889a = i10;
        this.f17890b = str;
        this.f17891c = j10;
        this.f17892d = l;
        if (i10 == 1) {
            this.f17895g = f10 != null ? Double.valueOf(f10.doubleValue()) : null;
        } else {
            this.f17895g = d10;
        }
        this.f17893e = str2;
        this.f17894f = str3;
    }
}
