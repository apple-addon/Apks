package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        boolean zL = false;
        boolean zL2 = false;
        int iQ = 0;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                zL = p304oe.b.l(parcel, i10);
            } else if (c10 == 3) {
                zL2 = p304oe.b.l(parcel, i10);
            } else if (c10 != 4) {
                p304oe.b.u(parcel, i10);
            } else {
                iQ = p304oe.b.q(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new E0(iQ, zL, zL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new E0[i10];
    }
}
