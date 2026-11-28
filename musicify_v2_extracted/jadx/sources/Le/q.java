package Le;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;
import p283ne.C5528c;
import p283ne.C5537l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends p304oe.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocationRequest f11704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<C5528c> f11705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f11710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f11711h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11712j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f11713k;
    public long l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final List<C5528c> f11703x = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<q> CREATOR = new r();

    public q(LocationRequest locationRequest, List<C5528c> list, String str, boolean z10, boolean z11, boolean z12, String str2, boolean z13, boolean z14, String str3, long j10) {
        this.f11704a = locationRequest;
        this.f11705b = list;
        this.f11706c = str;
        this.f11707d = z10;
        this.f11708e = z11;
        this.f11709f = z12;
        this.f11710g = str2;
        this.f11711h = z13;
        this.f11712j = z14;
        this.f11713k = str3;
        this.l = j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (C5537l.a(this.f11704a, qVar.f11704a) && C5537l.a(this.f11705b, qVar.f11705b) && C5537l.a(this.f11706c, qVar.f11706c) && this.f11707d == qVar.f11707d && this.f11708e == qVar.f11708e && this.f11709f == qVar.f11709f && C5537l.a(this.f11710g, qVar.f11710g) && this.f11711h == qVar.f11711h && this.f11712j == qVar.f11712j && C5537l.a(this.f11713k, qVar.f11713k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f11704a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f11704a);
        String str = this.f11706c;
        if (str != null) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        String str2 = this.f11710g;
        if (str2 != null) {
            sb2.append(" moduleId=");
            sb2.append(str2);
        }
        if (this.f11713k != null) {
            sb2.append(" contextAttributionTag=");
            sb2.append(this.f11713k);
        }
        sb2.append(" hideAppOps=");
        sb2.append(this.f11707d);
        sb2.append(" clients=");
        sb2.append(this.f11705b);
        sb2.append(" forceCoarseLocation=");
        sb2.append(this.f11708e);
        if (this.f11709f) {
            sb2.append(" exemptFromBackgroundThrottle");
        }
        if (this.f11711h) {
            sb2.append(" locationSettingsIgnored");
        }
        if (this.f11712j) {
            sb2.append(" inaccurateLocationsDelayed");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 1, this.f11704a, i10);
        C4609h0.v(parcel, 5, this.f11705b);
        C4609h0.s(parcel, 6, this.f11706c);
        C4609h0.w(parcel, 7, 4);
        parcel.writeInt(this.f11707d ? 1 : 0);
        C4609h0.w(parcel, 8, 4);
        parcel.writeInt(this.f11708e ? 1 : 0);
        C4609h0.w(parcel, 9, 4);
        parcel.writeInt(this.f11709f ? 1 : 0);
        C4609h0.s(parcel, 10, this.f11710g);
        C4609h0.w(parcel, 11, 4);
        parcel.writeInt(this.f11711h ? 1 : 0);
        boolean z10 = this.f11712j;
        C4609h0.w(parcel, 12, 4);
        parcel.writeInt(z10 ? 1 : 0);
        C4609h0.s(parcel, 13, this.f11713k);
        long j10 = this.l;
        C4609h0.w(parcel, 14, 8);
        parcel.writeLong(j10);
        C4609h0.y(parcel, iX);
    }
}
