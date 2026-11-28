package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16572K0 extends AbstractC21206a {
    public static final Parcelable.Creator<C16572K0> CREATOR = new C16580L0();

    /* JADX INFO: renamed from: a */
    public final int f54373a;

    /* JADX INFO: renamed from: b */
    public final boolean f54374b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f54375c;

    /* JADX INFO: renamed from: d */
    public final int f54376d;

    /* JADX INFO: renamed from: e */
    public final String f54377e;

    /* JADX INFO: renamed from: f */
    public final boolean f54378f;

    public C16572K0(int i10, boolean z10, ArrayList arrayList, int i11, String str, boolean z11) {
        ArrayList arrayList2 = new ArrayList();
        this.f54375c = arrayList2;
        this.f54373a = i10;
        this.f54374b = z10;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.f54376d = i11;
        this.f54377e = str;
        this.f54378f = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f54373a);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f54374b ? 1 : 0);
        C17167h0.m21492t(parcel, 4, this.f54375c);
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(this.f54376d);
        C17167h0.m21491s(parcel, 6, this.f54377e);
        C17167h0.m21495w(parcel, 7, 4);
        parcel.writeInt(this.f54378f ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
