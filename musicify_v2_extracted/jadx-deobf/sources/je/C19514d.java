package je;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: je.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19514d extends AbstractC21206a {
    public static final Parcelable.Creator<C19514d> CREATOR = new C19524n();

    /* JADX INFO: renamed from: a */
    public final String f62737a;

    /* JADX INFO: renamed from: b */
    @Deprecated
    public final int f62738b;

    /* JADX INFO: renamed from: c */
    public final long f62739c;

    /* JADX INFO: renamed from: d */
    public final boolean f62740d;

    public C19514d(String str, int i10, long j10, boolean z10) {
        this.f62737a = str;
        this.f62738b = i10;
        this.f62739c = j10;
        this.f62740d = z10;
    }

    /* JADX INFO: renamed from: a0 */
    public final long m25883a0() {
        long j10 = this.f62739c;
        return j10 == -1 ? this.f62738b : j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C19514d) {
            C19514d c19514d = (C19514d) obj;
            if (C20854l.m27418a(this.f62737a, c19514d.f62737a) && m25883a0() == c19514d.m25883a0() && this.f62740d == c19514d.f62740d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f62737a, Long.valueOf(m25883a0()), Boolean.valueOf(this.f62740d)});
    }

    public final String toString() {
        C20854l.a aVar = new C20854l.a(this);
        aVar.m27419a(this.f62737a, "name");
        aVar.m27419a(Long.valueOf(m25883a0()), "version");
        aVar.m27419a(Boolean.valueOf(this.f62740d), "is_fully_rolled_out");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 1, this.f62737a);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f62738b);
        long jM25883a0 = m25883a0();
        C17167h0.m21495w(parcel, 3, 8);
        parcel.writeLong(jM25883a0);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f62740d ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C19514d(String str, long j10) {
        this(str, -1, j10, false);
    }
}
