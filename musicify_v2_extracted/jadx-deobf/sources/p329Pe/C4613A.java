package p329Pe;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Pe.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4613A extends AbstractC21206a {
    public static final Parcelable.Creator<C4613A> CREATOR = new C4614B();

    /* JADX INFO: renamed from: a */
    public final boolean f15586a;

    /* JADX INFO: renamed from: b */
    public final long f15587b;

    /* JADX INFO: renamed from: c */
    public final float f15588c;

    /* JADX INFO: renamed from: d */
    public final long f15589d;

    /* JADX INFO: renamed from: e */
    public final int f15590e;

    public C4613A() {
        this(true, 50L, 0.0f, Long.MAX_VALUE, Log.LOG_LEVEL_OFF);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4613A)) {
            return false;
        }
        C4613A c4613a = (C4613A) obj;
        return this.f15586a == c4613a.f15586a && this.f15587b == c4613a.f15587b && Float.compare(this.f15588c, c4613a.f15588c) == 0 && this.f15589d == c4613a.f15589d && this.f15590e == c4613a.f15590e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f15586a), Long.valueOf(this.f15587b), Float.valueOf(this.f15588c), Long.valueOf(this.f15589d), Integer.valueOf(this.f15590e)});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceOrientationRequest[mShouldUseMag=");
        sb2.append(this.f15586a);
        sb2.append(" mMinimumSamplingPeriodMs=");
        sb2.append(this.f15587b);
        sb2.append(" mSmallestAngleChangeRadians=");
        sb2.append(this.f15588c);
        long j10 = this.f15589d;
        if (j10 != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb2.append(" expireIn=");
            sb2.append(j10 - jElapsedRealtime);
            sb2.append("ms");
        }
        int i10 = this.f15590e;
        if (i10 != Integer.MAX_VALUE) {
            sb2.append(" num=");
            sb2.append(i10);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f15586a ? 1 : 0);
        C17167h0.m21495w(parcel, 2, 8);
        parcel.writeLong(this.f15587b);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeFloat(this.f15588c);
        C17167h0.m21495w(parcel, 4, 8);
        parcel.writeLong(this.f15589d);
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(this.f15590e);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C4613A(boolean z10, long j10, float f10, long j11, int i10) {
        this.f15586a = z10;
        this.f15587b = j10;
        this.f15588c = f10;
        this.f15589d = j11;
        this.f15590e = i10;
    }
}
