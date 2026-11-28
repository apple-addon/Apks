package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16524E0 extends AbstractC21206a {
    public static final Parcelable.Creator<C16524E0> CREATOR = new C16532F0();

    /* JADX INFO: renamed from: a */
    public final boolean f54324a;

    /* JADX INFO: renamed from: b */
    public final boolean f54325b;

    /* JADX INFO: renamed from: c */
    public final int f54326c;

    public C16524E0(int i10, boolean z10, boolean z11) {
        this.f54324a = z10;
        this.f54325b = z11;
        this.f54326c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f54324a ? 1 : 0);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f54325b ? 1 : 0);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f54326c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
