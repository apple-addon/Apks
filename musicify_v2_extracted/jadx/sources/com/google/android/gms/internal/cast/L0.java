package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        int iQ = 0;
        boolean zL = false;
        int iQ2 = 0;
        boolean zL2 = false;
        ArrayList<String> arrayListH = null;
        String strG = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    iQ = p304oe.b.q(parcel, i10);
                    break;
                case 3:
                    zL = p304oe.b.l(parcel, i10);
                    break;
                case 4:
                    arrayListH = p304oe.b.h(parcel, i10);
                    break;
                case 5:
                    iQ2 = p304oe.b.q(parcel, i10);
                    break;
                case 6:
                    strG = p304oe.b.g(parcel, i10);
                    break;
                case 7:
                    zL2 = p304oe.b.l(parcel, i10);
                    break;
                default:
                    p304oe.b.u(parcel, i10);
                    break;
            }
        }
        p304oe.b.k(parcel, iV);
        return new K0(iQ, zL, arrayListH, iQ2, strG, zL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new K0[i10];
    }
}
