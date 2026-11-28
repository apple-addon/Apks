package com.google.android.gms.location;

import Pe.u;
import Pe.y;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LocationAvailability extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public int f54188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public int f54189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f54190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y[] f54192e;

    public final boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f54188a == locationAvailability.f54188a && this.f54189b == locationAvailability.f54189b && this.f54190c == locationAvailability.f54190c && this.f54191d == locationAvailability.f54191d && Arrays.equals(this.f54192e, locationAvailability.f54192e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f54191d), Integer.valueOf(this.f54188a), Integer.valueOf(this.f54189b), Long.valueOf(this.f54190c), this.f54192e});
    }

    public final String toString() {
        boolean z10 = this.f54191d < 1000;
        StringBuilder sb2 = new StringBuilder(48);
        sb2.append("LocationAvailability[isLocationAvailable: ");
        sb2.append(z10);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f54188a);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f54189b);
        C4609h0.w(parcel, 3, 8);
        parcel.writeLong(this.f54190c);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f54191d);
        C4609h0.u(parcel, 5, this.f54192e, i10);
        C4609h0.y(parcel, iX);
    }
}
