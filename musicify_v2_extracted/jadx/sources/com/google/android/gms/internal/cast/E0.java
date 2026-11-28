package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E0 extends p304oe.a {
    public static final Parcelable.Creator<E0> CREATOR = new F0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f52888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f52889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f52890c;

    public E0(int i10, boolean z10, boolean z11) {
        this.f52888a = z10;
        this.f52889b = z11;
        this.f52890c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f52888a ? 1 : 0);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f52889b ? 1 : 0);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f52890c);
        C4609h0.y(parcel, iX);
    }
}
