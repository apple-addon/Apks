package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4536x0 extends p304oe.a {
    public static final Parcelable.Creator<C4536x0> CREATOR = new C4544y0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f53360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f53361b;

    public C4536x0(boolean z10, int i10) {
        this.f53360a = z10;
        this.f53361b = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f53360a ? 1 : 0);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f53361b);
        C4609h0.y(parcel, iX);
    }
}
