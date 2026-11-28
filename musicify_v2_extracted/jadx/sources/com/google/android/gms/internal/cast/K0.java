package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K0 extends p304oe.a {
    public static final Parcelable.Creator<K0> CREATOR = new L0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f52937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f52938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f52939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f52940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f52942f;

    public K0(int i10, boolean z10, ArrayList arrayList, int i11, String str, boolean z11) {
        ArrayList arrayList2 = new ArrayList();
        this.f52939c = arrayList2;
        this.f52937a = i10;
        this.f52938b = z10;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.f52940d = i11;
        this.f52941e = str;
        this.f52942f = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f52937a);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f52938b ? 1 : 0);
        C4609h0.t(parcel, 4, this.f52939c);
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(this.f52940d);
        C4609h0.s(parcel, 6, this.f52941e);
        C4609h0.w(parcel, 7, 4);
        parcel.writeInt(this.f52942f ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
