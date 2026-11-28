package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Arrays;
import p283ne.C5537l;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4512u0 extends p304oe.a {
    public static final Parcelable.Creator<C4512u0> CREATOR = new C4504t0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f53324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f53325c;

    public C4512u0(String str, byte[] bArr, ArrayList arrayList) {
        this.f53323a = str;
        this.f53324b = bArr;
        this.f53325c = arrayList == null ? new ArrayList(0) : new ArrayList(arrayList);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4512u0)) {
            return false;
        }
        C4512u0 c4512u0 = (C4512u0) obj;
        return C5537l.a(this.f53323a, c4512u0.f53323a) && C5537l.a(this.f53324b, c4512u0.f53324b) && C5537l.a(this.f53325c, c4512u0.f53325c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f53323a, this.f53324b, this.f53325c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 1, this.f53323a);
        C4609h0.l(parcel, 2, this.f53324b);
        C4609h0.o(parcel, 3, new ArrayList(this.f53325c));
        C4609h0.y(parcel, iX);
    }
}
