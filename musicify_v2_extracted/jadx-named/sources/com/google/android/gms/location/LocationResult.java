package com.google.android.gms.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p118F9.C1365k;
import p329Pe.C4639w;
import p799oe.AbstractC21206a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LocationResult extends AbstractC21206a implements ReflectedParcelable {

    /* JADX INFO: renamed from: a */
    public final List<Location> f55648a;

    /* JADX INFO: renamed from: b */
    public static final List<Location> f55647b = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<LocationResult> CREATOR = new C4639w();

    public LocationResult(List<Location> list) {
        this.f55648a = list;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        int size = locationResult.f55648a.size();
        List<Location> list = this.f55648a;
        if (size != list.size()) {
            return false;
        }
        Iterator<Location> it = locationResult.f55648a.iterator();
        Iterator<Location> it2 = list.iterator();
        while (it.hasNext()) {
            if (it2.next().getTime() != it.next().getTime()) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator<Location> it = this.f55648a.iterator();
        int i10 = 17;
        while (it.hasNext()) {
            long time = it.next().getTime();
            i10 = (i10 * 31) + ((int) (time ^ (time >>> 32)));
        }
        return i10;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f55648a);
        return C1365k.m2299c(new StringBuilder(strValueOf.length() + 27), "LocationResult[locations: ", strValueOf, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21494v(parcel, 1, this.f55648a);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
