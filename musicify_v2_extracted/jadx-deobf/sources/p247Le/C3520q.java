package p247Le;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;
import ne.C20836c;
import ne.C20854l;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Le.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3520q extends AbstractC21206a {

    /* JADX INFO: renamed from: a */
    public final LocationRequest f11839a;

    /* JADX INFO: renamed from: b */
    public final List<C20836c> f11840b;

    /* JADX INFO: renamed from: c */
    public final String f11841c;

    /* JADX INFO: renamed from: d */
    public final boolean f11842d;

    /* JADX INFO: renamed from: e */
    public final boolean f11843e;

    /* JADX INFO: renamed from: f */
    public final boolean f11844f;

    /* JADX INFO: renamed from: g */
    public final String f11845g;

    /* JADX INFO: renamed from: h */
    public final boolean f11846h;

    /* JADX INFO: renamed from: j */
    public boolean f11847j;

    /* JADX INFO: renamed from: k */
    public String f11848k;

    /* JADX INFO: renamed from: l */
    public long f11849l;

    /* JADX INFO: renamed from: x */
    public static final List<C20836c> f11838x = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<C3520q> CREATOR = new C3521r();

    public C3520q(LocationRequest locationRequest, List<C20836c> list, String str, boolean z10, boolean z11, boolean z12, String str2, boolean z13, boolean z14, String str3, long j10) {
        this.f11839a = locationRequest;
        this.f11840b = list;
        this.f11841c = str;
        this.f11842d = z10;
        this.f11843e = z11;
        this.f11844f = z12;
        this.f11845g = str2;
        this.f11846h = z13;
        this.f11847j = z14;
        this.f11848k = str3;
        this.f11849l = j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3520q) {
            C3520q c3520q = (C3520q) obj;
            if (C20854l.m27418a(this.f11839a, c3520q.f11839a) && C20854l.m27418a(this.f11840b, c3520q.f11840b) && C20854l.m27418a(this.f11841c, c3520q.f11841c) && this.f11842d == c3520q.f11842d && this.f11843e == c3520q.f11843e && this.f11844f == c3520q.f11844f && C20854l.m27418a(this.f11845g, c3520q.f11845g) && this.f11846h == c3520q.f11846h && this.f11847j == c3520q.f11847j && C20854l.m27418a(this.f11848k, c3520q.f11848k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f11839a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f11839a);
        String str = this.f11841c;
        if (str != null) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        String str2 = this.f11845g;
        if (str2 != null) {
            sb2.append(" moduleId=");
            sb2.append(str2);
        }
        if (this.f11848k != null) {
            sb2.append(" contextAttributionTag=");
            sb2.append(this.f11848k);
        }
        sb2.append(" hideAppOps=");
        sb2.append(this.f11842d);
        sb2.append(" clients=");
        sb2.append(this.f11840b);
        sb2.append(" forceCoarseLocation=");
        sb2.append(this.f11843e);
        if (this.f11844f) {
            sb2.append(" exemptFromBackgroundThrottle");
        }
        if (this.f11846h) {
            sb2.append(" locationSettingsIgnored");
        }
        if (this.f11847j) {
            sb2.append(" inaccurateLocationsDelayed");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 1, this.f11839a, i10);
        C17167h0.m21494v(parcel, 5, this.f11840b);
        C17167h0.m21491s(parcel, 6, this.f11841c);
        C17167h0.m21495w(parcel, 7, 4);
        parcel.writeInt(this.f11842d ? 1 : 0);
        C17167h0.m21495w(parcel, 8, 4);
        parcel.writeInt(this.f11843e ? 1 : 0);
        C17167h0.m21495w(parcel, 9, 4);
        parcel.writeInt(this.f11844f ? 1 : 0);
        C17167h0.m21491s(parcel, 10, this.f11845g);
        C17167h0.m21495w(parcel, 11, 4);
        parcel.writeInt(this.f11846h ? 1 : 0);
        boolean z10 = this.f11847j;
        C17167h0.m21495w(parcel, 12, 4);
        parcel.writeInt(z10 ? 1 : 0);
        C17167h0.m21491s(parcel, 13, this.f11848k);
        long j10 = this.f11849l;
        C17167h0.m21495w(parcel, 14, 8);
        parcel.writeLong(j10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
