package Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends p304oe.a {
    public static final Parcelable.Creator<G> CREATOR = new J();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f17260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17262d;

    public G(G g10, long j10) {
        C5538m.h(g10);
        this.f17259a = g10.f17259a;
        this.f17260b = g10.f17260b;
        this.f17261c = g10.f17261c;
        this.f17262d = j10;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f17260b);
        StringBuilder sb2 = new StringBuilder("origin=");
        sb2.append(this.f17261c);
        sb2.append(",name=");
        return F9.k.c(sb2, this.f17259a, ",params=", strValueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f17259a);
        C4609h0.r(parcel, 3, this.f17260b, i10);
        C4609h0.s(parcel, 4, this.f17261c);
        C4609h0.w(parcel, 5, 8);
        parcel.writeLong(this.f17262d);
        C4609h0.y(parcel, iX);
    }

    public G(String str, F f10, String str2, long j10) {
        this.f17259a = str;
        this.f17260b = f10;
        this.f17261c = str2;
        this.f17262d = j10;
    }
}
