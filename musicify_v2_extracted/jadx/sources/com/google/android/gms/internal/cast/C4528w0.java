package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4528w0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        boolean zL = false;
        ArrayList arrayListJ = null;
        boolean zL2 = false;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                arrayListJ = p304oe.b.j(parcel, i10, C4512u0.CREATOR);
            } else if (c10 == 2) {
                zL = p304oe.b.l(parcel, i10);
            } else if (c10 != 3) {
                p304oe.b.u(parcel, i10);
            } else {
                zL2 = p304oe.b.l(parcel, i10);
            }
        }
        p304oe.b.k(parcel, iV);
        return new C4520v0(arrayListJ, zL, zL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C4520v0[i10];
    }
}
