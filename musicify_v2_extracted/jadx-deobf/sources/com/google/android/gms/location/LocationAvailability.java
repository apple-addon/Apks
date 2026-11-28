package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p329Pe.C4637u;
import p329Pe.C4641y;
import p799oe.AbstractC21206a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LocationAvailability extends AbstractC21206a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new C4637u();

    /* JADX INFO: renamed from: a */
    @Deprecated
    public int f55633a;

    /* JADX INFO: renamed from: b */
    @Deprecated
    public int f55634b;

    /* JADX INFO: renamed from: c */
    public long f55635c;

    /* JADX INFO: renamed from: d */
    public int f55636d;

    /* JADX INFO: renamed from: e */
    public C4641y[] f55637e;

    public final boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f55633a == locationAvailability.f55633a && this.f55634b == locationAvailability.f55634b && this.f55635c == locationAvailability.f55635c && this.f55636d == locationAvailability.f55636d && Arrays.equals(this.f55637e, locationAvailability.f55637e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f55636d), Integer.valueOf(this.f55633a), Integer.valueOf(this.f55634b), Long.valueOf(this.f55635c), this.f55637e});
    }

    public final String toString() {
        boolean z10 = this.f55636d < 1000;
        StringBuilder sb2 = new StringBuilder(48);
        sb2.append("LocationAvailability[isLocationAvailable: ");
        sb2.append(z10);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f55633a);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f55634b);
        C17167h0.m21495w(parcel, 3, 8);
        parcel.writeLong(this.f55635c);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f55636d);
        C17167h0.m21493u(parcel, 5, this.f55637e, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
