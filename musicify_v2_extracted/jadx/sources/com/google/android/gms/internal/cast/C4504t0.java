package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4504t0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        String strG = null;
        byte[] bArrB = null;
        ArrayList<Integer> arrayListD = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                strG = p304oe.b.g(parcel, i10);
            } else if (c10 == 2) {
                bArrB = p304oe.b.b(parcel, i10);
            } else if (c10 != 3) {
                p304oe.b.u(parcel, i10);
            } else {
                arrayListD = p304oe.b.d(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new C4512u0(strG, bArrB, arrayListD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C4512u0[i10];
    }
}
