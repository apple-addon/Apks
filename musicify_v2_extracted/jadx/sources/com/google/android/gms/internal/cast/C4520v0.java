package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Arrays;
import p283ne.C5537l;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4520v0 extends p304oe.a {
    public static final Parcelable.Creator<C4520v0> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f53331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f53332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53333c;

    static {
        new C4520v0(null, false, false);
        CREATOR = new C4528w0();
    }

    public C4520v0(ArrayList arrayList, boolean z10, boolean z11) {
        this.f53331a = arrayList == null ? new ArrayList(0) : new ArrayList(arrayList);
        this.f53332b = z10;
        this.f53333c = z11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4520v0)) {
            return false;
        }
        C4520v0 c4520v0 = (C4520v0) obj;
        return C5537l.a(this.f53331a, c4520v0.f53331a) && C5537l.a(Boolean.valueOf(this.f53332b), Boolean.valueOf(c4520v0.f53332b));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f53331a, Boolean.valueOf(this.f53332b)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.v(parcel, 1, new ArrayList(this.f53331a));
        C4609h0.w(parcel, 2, 4);
        parcel.writeInt(this.f53332b ? 1 : 0);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f53333c ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
