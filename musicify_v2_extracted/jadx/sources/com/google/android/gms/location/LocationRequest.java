package com.google.android.gms.location;

import Pe.v;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LocationRequest extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54193a = 102;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f54194b = 3600000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f54195c = 600000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f54196d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f54197e = Long.MAX_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f54198f = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f54199g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f54200h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f54201j = false;

    @Deprecated
    public LocationRequest() {
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        if (this.f54193a != locationRequest.f54193a) {
            return false;
        }
        long j10 = this.f54194b;
        long j11 = locationRequest.f54194b;
        if (j10 != j11 || this.f54195c != locationRequest.f54195c || this.f54196d != locationRequest.f54196d || this.f54197e != locationRequest.f54197e || this.f54198f != locationRequest.f54198f || this.f54199g != locationRequest.f54199g) {
            return false;
        }
        long j12 = this.f54200h;
        if (j12 >= j10) {
            j10 = j12;
        }
        long j13 = locationRequest.f54200h;
        if (j13 >= j11) {
            j11 = j13;
        }
        return j10 == j11 && this.f54201j == locationRequest.f54201j;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f54193a), Long.valueOf(this.f54194b), Float.valueOf(this.f54199g), Long.valueOf(this.f54200h)});
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Request[");
        int i10 = this.f54193a;
        if (i10 == 100) {
            str = "PRIORITY_HIGH_ACCURACY";
        } else if (i10 == 102) {
            str = "PRIORITY_BALANCED_POWER_ACCURACY";
        } else if (i10 != 104) {
            str = i10 != 105 ? "???" : "PRIORITY_NO_POWER";
        } else {
            str = "PRIORITY_LOW_POWER";
        }
        sb2.append(str);
        if (this.f54193a != 105) {
            sb2.append(" requested=");
            sb2.append(this.f54194b);
            sb2.append("ms");
        }
        sb2.append(" fastest=");
        sb2.append(this.f54195c);
        sb2.append("ms");
        long j10 = this.f54194b;
        long j11 = this.f54200h;
        if (j11 > j10) {
            sb2.append(" maxWait=");
            sb2.append(j11);
            sb2.append("ms");
        }
        float f10 = this.f54199g;
        if (f10 > 0.0f) {
            sb2.append(" smallestDisplacement=");
            sb2.append(f10);
            sb2.append("m");
        }
        long j12 = this.f54197e;
        if (j12 != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb2.append(" expireIn=");
            sb2.append(j12 - jElapsedRealtime);
            sb2.append("ms");
        }
        int i11 = this.f54198f;
        if (i11 != Integer.MAX_VALUE) {
            sb2.append(" num=");
            sb2.append(i11);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        int i11 = this.f54193a;
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(i11);
        long j10 = this.f54194b;
        C4609h0.w(parcel, 2, 8);
        parcel.writeLong(j10);
        long j11 = this.f54195c;
        C4609h0.w(parcel, 3, 8);
        parcel.writeLong(j11);
        boolean z10 = this.f54196d;
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(z10 ? 1 : 0);
        long j12 = this.f54197e;
        C4609h0.w(parcel, 5, 8);
        parcel.writeLong(j12);
        C4609h0.w(parcel, 6, 4);
        parcel.writeInt(this.f54198f);
        C4609h0.w(parcel, 7, 4);
        parcel.writeFloat(this.f54199g);
        C4609h0.w(parcel, 8, 8);
        parcel.writeLong(this.f54200h);
        boolean z11 = this.f54201j;
        C4609h0.w(parcel, 9, 4);
        parcel.writeInt(z11 ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
