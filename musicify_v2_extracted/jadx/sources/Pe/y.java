package Pe;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends p304oe.a {
    public static final Parcelable.Creator<y> CREATOR = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f15430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f15431d;

    public y(long j10, int i10, int i11, long j11) {
        this.f15428a = i10;
        this.f15429b = i11;
        this.f15430c = j10;
        this.f15431d = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (this.f15428a == yVar.f15428a && this.f15429b == yVar.f15429b && this.f15430c == yVar.f15430c && this.f15431d == yVar.f15431d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f15429b), Integer.valueOf(this.f15428a), Long.valueOf(this.f15431d), Long.valueOf(this.f15430c)});
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f15428a + " Cell status: " + this.f15429b + " elapsed time NS: " + this.f15431d + " system time ms: " + this.f15430c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f15428a);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f15429b);
        C4609h0.w(parcel, 3, 8);
        parcel.writeLong(this.f15430c);
        C4609h0.w(parcel, 4, 8);
        parcel.writeLong(this.f15431d);
        C4609h0.y(parcel, iX);
    }
}
