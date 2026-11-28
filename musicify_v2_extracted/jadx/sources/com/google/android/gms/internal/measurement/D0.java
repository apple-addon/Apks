package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D0 implements Parcelable.Creator<A0> {
    @Override // android.os.Parcelable.Creator
    public final A0 createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        int iQ = 0;
        String strG = null;
        Intent intent = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iQ = p304oe.b.q(parcel, i10);
            } else if (c10 == 2) {
                strG = p304oe.b.g(parcel, i10);
            } else if (c10 != 3) {
                p304oe.b.u(parcel, i10);
            } else {
                intent = (Intent) p304oe.b.f(parcel, i10, Intent.CREATOR);
            }
        }
        p304oe.b.k(parcel, iV);
        return new A0(iQ, strG, intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ A0[] newArray(int i10) {
        return new A0[i10];
    }
}
