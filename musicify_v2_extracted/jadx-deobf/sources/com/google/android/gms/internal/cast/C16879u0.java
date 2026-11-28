package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Arrays;
import ne.C20854l;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16879u0 extends AbstractC21206a {
    public static final Parcelable.Creator<C16879u0> CREATOR = new C16870t0();

    /* JADX INFO: renamed from: a */
    public final String f54764a;

    /* JADX INFO: renamed from: b */
    public final byte[] f54765b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f54766c;

    public C16879u0(String str, byte[] bArr, ArrayList arrayList) {
        this.f54764a = str;
        this.f54765b = bArr;
        this.f54766c = arrayList == null ? new ArrayList(0) : new ArrayList(arrayList);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C16879u0)) {
            return false;
        }
        C16879u0 c16879u0 = (C16879u0) obj;
        return C20854l.m27418a(this.f54764a, c16879u0.f54764a) && C20854l.m27418a(this.f54765b, c16879u0.f54765b) && C20854l.m27418a(this.f54766c, c16879u0.f54766c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f54764a, this.f54765b, this.f54766c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 1, this.f54764a);
        C17167h0.m21484l(parcel, 2, this.f54765b);
        C17167h0.m21487o(parcel, 3, new ArrayList(this.f54766c));
        C17167h0.m21497y(parcel, iM21496x);
    }
}
