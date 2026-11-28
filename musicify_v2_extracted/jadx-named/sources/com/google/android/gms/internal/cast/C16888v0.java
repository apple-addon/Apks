package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Arrays;
import ne.C20854l;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16888v0 extends AbstractC21206a {
    public static final Parcelable.Creator<C16888v0> CREATOR;

    /* JADX INFO: renamed from: a */
    public final ArrayList f54772a;

    /* JADX INFO: renamed from: b */
    public final boolean f54773b;

    /* JADX INFO: renamed from: c */
    public final boolean f54774c;

    static {
        new C16888v0(null, false, false);
        CREATOR = new C16897w0();
    }

    public C16888v0(ArrayList arrayList, boolean z10, boolean z11) {
        this.f54772a = arrayList == null ? new ArrayList(0) : new ArrayList(arrayList);
        this.f54773b = z10;
        this.f54774c = z11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C16888v0)) {
            return false;
        }
        C16888v0 c16888v0 = (C16888v0) obj;
        return C20854l.m27418a(this.f54772a, c16888v0.f54772a) && C20854l.m27418a(Boolean.valueOf(this.f54773b), Boolean.valueOf(c16888v0.f54773b));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f54772a, Boolean.valueOf(this.f54773b)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21494v(parcel, 1, new ArrayList(this.f54772a));
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f54773b ? 1 : 0);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f54774c ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
