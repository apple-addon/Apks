package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Re.i4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5295i4 extends AbstractC21206a {
    public static final Parcelable.Creator<C5295i4> CREATOR = new C5319m4();

    /* JADX INFO: renamed from: a */
    public final int f18121a;

    /* JADX INFO: renamed from: b */
    public final String f18122b;

    /* JADX INFO: renamed from: c */
    public final long f18123c;

    /* JADX INFO: renamed from: d */
    public final Long f18124d;

    /* JADX INFO: renamed from: e */
    public final String f18125e;

    /* JADX INFO: renamed from: f */
    public final String f18126f;

    /* JADX INFO: renamed from: g */
    public final Double f18127g;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5295i4(C5313l4 c5313l4) {
        String str = c5313l4.f18216c;
        this(c5313l4.f18217d, c5313l4.f18218e, str, c5313l4.f18215b);
    }

    /* JADX INFO: renamed from: a */
    public final Object m7736a() {
        Long l = this.f18124d;
        if (l != null) {
            return l;
        }
        Double d10 = this.f18127g;
        if (d10 != null) {
            return d10;
        }
        String str = this.f18125e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f18121a);
        C17167h0.m21491s(parcel, 2, this.f18122b);
        C17167h0.m21495w(parcel, 3, 8);
        parcel.writeLong(this.f18123c);
        Long l = this.f18124d;
        if (l != null) {
            C17167h0.m21495w(parcel, 4, 8);
            parcel.writeLong(l.longValue());
        }
        C17167h0.m21491s(parcel, 6, this.f18125e);
        C17167h0.m21491s(parcel, 7, this.f18126f);
        Double d10 = this.f18127g;
        if (d10 != null) {
            C17167h0.m21495w(parcel, 8, 8);
            parcel.writeDouble(d10.doubleValue());
        }
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C5295i4(long j10, Object obj, String str, String str2) {
        C20856m.m27424e(str);
        this.f18121a = 2;
        this.f18122b = str;
        this.f18123c = j10;
        this.f18126f = str2;
        if (obj == null) {
            this.f18124d = null;
            this.f18127g = null;
            this.f18125e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f18124d = (Long) obj;
            this.f18127g = null;
            this.f18125e = null;
        } else if (obj instanceof String) {
            this.f18124d = null;
            this.f18127g = null;
            this.f18125e = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("User attribute given of un-supported type");
            }
            this.f18124d = null;
            this.f18127g = (Double) obj;
            this.f18125e = null;
        }
    }

    public C5295i4(int i10, String str, long j10, Long l, Float f10, String str2, String str3, Double d10) {
        this.f18121a = i10;
        this.f18122b = str;
        this.f18123c = j10;
        this.f18124d = l;
        if (i10 == 1) {
            this.f18127g = f10 != null ? Double.valueOf(f10.doubleValue()) : null;
        } else {
            this.f18127g = d10;
        }
        this.f18125e = str2;
        this.f18126f = str3;
    }
}
