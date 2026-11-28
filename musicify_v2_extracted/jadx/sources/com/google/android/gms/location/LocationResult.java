package com.google.android.gms.location;

import F9.k;
import Pe.w;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LocationResult extends a implements ReflectedParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<Location> f54203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List<Location> f54202b = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<LocationResult> CREATOR = new w();

    public LocationResult(List<Location> list) {
        this.f54203a = list;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        int size = locationResult.f54203a.size();
        List<Location> list = this.f54203a;
        if (size != list.size()) {
            return false;
        }
        Iterator<Location> it = locationResult.f54203a.iterator();
        Iterator<Location> it2 = list.iterator();
        while (it.hasNext()) {
            if (it2.next().getTime() != it.next().getTime()) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator<Location> it = this.f54203a.iterator();
        int i10 = 17;
        while (it.hasNext()) {
            long time = it.next().getTime();
            i10 = (i10 * 31) + ((int) (time ^ (time >>> 32)));
        }
        return i10;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f54203a);
        return k.c(new StringBuilder(strValueOf.length() + 27), "LocationResult[locations: ", strValueOf, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.v(parcel, 1, this.f54203a);
        C4609h0.y(parcel, iX);
    }
}
