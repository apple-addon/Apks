package p206je;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p304oe.a;

/* JADX INFO: renamed from: je.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5157d extends a {
    public static final Parcelable.Creator<C5157d> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public final int f61149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f61150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f61151d;

    public C5157d(String str, int i10, long j10, boolean z10) {
        this.f61148a = str;
        this.f61149b = i10;
        this.f61150c = j10;
        this.f61151d = z10;
    }

    public final long a0() {
        long j10 = this.f61150c;
        return j10 == -1 ? this.f61149b : j10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5157d) {
            C5157d c5157d = (C5157d) obj;
            if (C5537l.a(this.f61148a, c5157d.f61148a) && a0() == c5157d.a0() && this.f61151d == c5157d.f61151d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f61148a, Long.valueOf(a0()), Boolean.valueOf(this.f61151d)});
    }

    public final String toString() {
        C5537l.a aVar = new C5537l.a(this);
        aVar.a(this.f61148a, "name");
        aVar.a(Long.valueOf(a0()), "version");
        aVar.a(Boolean.valueOf(this.f61151d), "is_fully_rolled_out");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 1, this.f61148a);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f61149b);
        long jA0 = a0();
        C4609h0.w(parcel, 3, 8);
        parcel.writeLong(jA0);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f61151d ? 1 : 0);
        C4609h0.y(parcel, iX);
    }

    public C5157d(String str, long j10) {
        this(str, -1, j10, false);
    }
}
