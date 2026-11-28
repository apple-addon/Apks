package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4720x0 extends p304oe.a {
    public static final Parcelable.Creator<C4720x0> CREATOR = new B0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f53918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f53922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f53923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f53924h;

    public C4720x0(long j10, long j11, boolean z10, String str, String str2, String str3, Bundle bundle, String str4) {
        this.f53917a = j10;
        this.f53918b = j11;
        this.f53919c = z10;
        this.f53920d = str;
        this.f53921e = str2;
        this.f53922f = str3;
        this.f53923g = bundle;
        this.f53924h = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 8);
        parcel.writeLong(this.f53917a);
        C4609h0.w(parcel, 2, 8);
        parcel.writeLong(this.f53918b);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f53919c ? 1 : 0);
        C4609h0.s(parcel, 4, this.f53920d);
        C4609h0.s(parcel, 5, this.f53921e);
        C4609h0.s(parcel, 6, this.f53922f);
        C4609h0.k(parcel, 7, this.f53923g);
        C4609h0.s(parcel, 8, this.f53924h);
        C4609h0.y(parcel, iX);
    }
}
