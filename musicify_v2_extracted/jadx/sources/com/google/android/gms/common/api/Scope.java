package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p227ke.r;
import p283ne.C5538m;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Scope extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f52820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f52821b;

    public Scope(int i10, String str) {
        C5538m.f(str, "scopeUri must not be null or empty");
        this.f52820a = i10;
        this.f52821b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f52821b.equals(((Scope) obj).f52821b);
    }

    public final int hashCode() {
        return this.f52821b.hashCode();
    }

    public final String toString() {
        return this.f52821b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f52820a);
        C4609h0.s(parcel, 2, this.f52821b);
        C4609h0.y(parcel, iX);
    }
}
