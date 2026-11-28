package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16906x0 extends AbstractC21206a {
    public static final Parcelable.Creator<C16906x0> CREATOR = new C16915y0();

    /* JADX INFO: renamed from: a */
    public final boolean f54801a;

    /* JADX INFO: renamed from: b */
    public final int f54802b;

    public C16906x0(boolean z10, int i10) {
        this.f54801a = z10;
        this.f54802b = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f54801a ? 1 : 0);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f54802b);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
