package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ke.C19937r;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Scope extends AbstractC21206a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new C19937r();

    /* JADX INFO: renamed from: a */
    public final int f54254a;

    /* JADX INFO: renamed from: b */
    public final String f54255b;

    public Scope(int i10, String str) {
        C20856m.m27425f(str, "scopeUri must not be null or empty");
        this.f54254a = i10;
        this.f54255b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f54255b.equals(((Scope) obj).f54255b);
    }

    public final int hashCode() {
        return this.f54255b.hashCode();
    }

    public final String toString() {
        return this.f54255b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f54254a);
        C17167h0.m21491s(parcel, 2, this.f54255b);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
