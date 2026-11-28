package p329Pe;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Pe.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4641y extends AbstractC21206a {
    public static final Parcelable.Creator<C4641y> CREATOR = new C4642z();

    /* JADX INFO: renamed from: a */
    public final int f15619a;

    /* JADX INFO: renamed from: b */
    public final int f15620b;

    /* JADX INFO: renamed from: c */
    public final long f15621c;

    /* JADX INFO: renamed from: d */
    public final long f15622d;

    public C4641y(long j10, int i10, int i11, long j11) {
        this.f15619a = i10;
        this.f15620b = i11;
        this.f15621c = j10;
        this.f15622d = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4641y) {
            C4641y c4641y = (C4641y) obj;
            if (this.f15619a == c4641y.f15619a && this.f15620b == c4641y.f15620b && this.f15621c == c4641y.f15621c && this.f15622d == c4641y.f15622d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f15620b), Integer.valueOf(this.f15619a), Long.valueOf(this.f15622d), Long.valueOf(this.f15621c)});
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f15619a + " Cell status: " + this.f15620b + " elapsed time NS: " + this.f15622d + " system time ms: " + this.f15621c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f15619a);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f15620b);
        C17167h0.m21495w(parcel, 3, 8);
        parcel.writeLong(this.f15621c);
        C17167h0.m21495w(parcel, 4, 8);
        parcel.writeLong(this.f15622d);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
