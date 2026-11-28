package Pe;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends p304oe.a {
    public static final Parcelable.Creator<A> CREATOR = new B();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f15395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f15397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f15398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15399e;

    public A() {
        this(true, 50L, 0.0f, Long.MAX_VALUE, Log.LOG_LEVEL_OFF);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return this.f15395a == a10.f15395a && this.f15396b == a10.f15396b && Float.compare(this.f15397c, a10.f15397c) == 0 && this.f15398d == a10.f15398d && this.f15399e == a10.f15399e;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f15395a), Long.valueOf(this.f15396b), Float.valueOf(this.f15397c), Long.valueOf(this.f15398d), Integer.valueOf(this.f15399e)});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceOrientationRequest[mShouldUseMag=");
        sb2.append(this.f15395a);
        sb2.append(" mMinimumSamplingPeriodMs=");
        sb2.append(this.f15396b);
        sb2.append(" mSmallestAngleChangeRadians=");
        sb2.append(this.f15397c);
        long j10 = this.f15398d;
        if (j10 != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb2.append(" expireIn=");
            sb2.append(j10 - jElapsedRealtime);
            sb2.append("ms");
        }
        int i10 = this.f15399e;
        if (i10 != Integer.MAX_VALUE) {
            sb2.append(" num=");
            sb2.append(i10);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f15395a ? 1 : 0);
        C4609h0.w(parcel, 2, 8);
        parcel.writeLong(this.f15396b);
        C4609h0.w(parcel, 3, 4);
        parcel.writeFloat(this.f15397c);
        C4609h0.w(parcel, 4, 8);
        parcel.writeLong(this.f15398d);
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(this.f15399e);
        C4609h0.y(parcel, iX);
    }

    public A(boolean z10, long j10, float f10, long j11, int i10) {
        this.f15395a = z10;
        this.f15396b = j10;
        this.f15397c = f10;
        this.f15398d = j11;
        this.f15399e = i10;
    }
}
