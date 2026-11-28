package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p329Pe.C4638v;
import p799oe.AbstractC21206a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LocationRequest extends AbstractC21206a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new C4638v();

    /* JADX INFO: renamed from: a */
    public int f55638a = 102;

    /* JADX INFO: renamed from: b */
    public long f55639b = 3600000;

    /* JADX INFO: renamed from: c */
    public long f55640c = 600000;

    /* JADX INFO: renamed from: d */
    public boolean f55641d = false;

    /* JADX INFO: renamed from: e */
    public long f55642e = Long.MAX_VALUE;

    /* JADX INFO: renamed from: f */
    public int f55643f = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: g */
    public float f55644g = 0.0f;

    /* JADX INFO: renamed from: h */
    public long f55645h = 0;

    /* JADX INFO: renamed from: j */
    public boolean f55646j = false;

    @Deprecated
    public LocationRequest() {
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        if (this.f55638a != locationRequest.f55638a) {
            return false;
        }
        long j10 = this.f55639b;
        long j11 = locationRequest.f55639b;
        if (j10 != j11 || this.f55640c != locationRequest.f55640c || this.f55641d != locationRequest.f55641d || this.f55642e != locationRequest.f55642e || this.f55643f != locationRequest.f55643f || this.f55644g != locationRequest.f55644g) {
            return false;
        }
        long j12 = this.f55645h;
        if (j12 >= j10) {
            j10 = j12;
        }
        long j13 = locationRequest.f55645h;
        if (j13 >= j11) {
            j11 = j13;
        }
        return j10 == j11 && this.f55646j == locationRequest.f55646j;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f55638a), Long.valueOf(this.f55639b), Float.valueOf(this.f55644g), Long.valueOf(this.f55645h)});
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Request[");
        int i10 = this.f55638a;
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
        if (this.f55638a != 105) {
            sb2.append(" requested=");
            sb2.append(this.f55639b);
            sb2.append("ms");
        }
        sb2.append(" fastest=");
        sb2.append(this.f55640c);
        sb2.append("ms");
        long j10 = this.f55639b;
        long j11 = this.f55645h;
        if (j11 > j10) {
            sb2.append(" maxWait=");
            sb2.append(j11);
            sb2.append("ms");
        }
        float f10 = this.f55644g;
        if (f10 > 0.0f) {
            sb2.append(" smallestDisplacement=");
            sb2.append(f10);
            sb2.append("m");
        }
        long j12 = this.f55642e;
        if (j12 != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb2.append(" expireIn=");
            sb2.append(j12 - jElapsedRealtime);
            sb2.append("ms");
        }
        int i11 = this.f55643f;
        if (i11 != Integer.MAX_VALUE) {
            sb2.append(" num=");
            sb2.append(i11);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        int i11 = this.f55638a;
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(i11);
        long j10 = this.f55639b;
        C17167h0.m21495w(parcel, 2, 8);
        parcel.writeLong(j10);
        long j11 = this.f55640c;
        C17167h0.m21495w(parcel, 3, 8);
        parcel.writeLong(j11);
        boolean z10 = this.f55641d;
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(z10 ? 1 : 0);
        long j12 = this.f55642e;
        C17167h0.m21495w(parcel, 5, 8);
        parcel.writeLong(j12);
        C17167h0.m21495w(parcel, 6, 4);
        parcel.writeInt(this.f55643f);
        C17167h0.m21495w(parcel, 7, 4);
        parcel.writeFloat(this.f55644g);
        C17167h0.m21495w(parcel, 8, 8);
        parcel.writeLong(this.f55645h);
        boolean z11 = this.f55646j;
        C17167h0.m21495w(parcel, 9, 4);
        parcel.writeInt(z11 ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
