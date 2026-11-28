package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17279x0 extends AbstractC21206a {
    public static final Parcelable.Creator<C17279x0> CREATOR = new C16938B0();

    /* JADX INFO: renamed from: a */
    public final long f55362a;

    /* JADX INFO: renamed from: b */
    public final long f55363b;

    /* JADX INFO: renamed from: c */
    public final boolean f55364c;

    /* JADX INFO: renamed from: d */
    public final String f55365d;

    /* JADX INFO: renamed from: e */
    public final String f55366e;

    /* JADX INFO: renamed from: f */
    public final String f55367f;

    /* JADX INFO: renamed from: g */
    public final Bundle f55368g;

    /* JADX INFO: renamed from: h */
    public final String f55369h;

    public C17279x0(long j10, long j11, boolean z10, String str, String str2, String str3, Bundle bundle, String str4) {
        this.f55362a = j10;
        this.f55363b = j11;
        this.f55364c = z10;
        this.f55365d = str;
        this.f55366e = str2;
        this.f55367f = str3;
        this.f55368g = bundle;
        this.f55369h = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 8);
        parcel.writeLong(this.f55362a);
        C17167h0.m21495w(parcel, 2, 8);
        parcel.writeLong(this.f55363b);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f55364c ? 1 : 0);
        C17167h0.m21491s(parcel, 4, this.f55365d);
        C17167h0.m21491s(parcel, 5, this.f55366e);
        C17167h0.m21491s(parcel, 6, this.f55367f);
        C17167h0.m21483k(parcel, 7, this.f55368g);
        C17167h0.m21491s(parcel, 8, this.f55369h);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
