package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B0 implements Parcelable.Creator<C4720x0> {
    @Override // android.os.Parcelable.Creator
    public final C4720x0 createFromParcel(Parcel parcel) {
        int iV = p304oe.b.v(parcel);
        long jS = 0;
        long jS2 = 0;
        boolean zL = false;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        Bundle bundleA = null;
        String strG4 = null;
        while (parcel.dataPosition() < iV) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    jS = p304oe.b.s(parcel, i10);
                    break;
                case 2:
                    jS2 = p304oe.b.s(parcel, i10);
                    break;
                case 3:
                    zL = p304oe.b.l(parcel, i10);
                    break;
                case 4:
                    strG = p304oe.b.g(parcel, i10);
                    break;
                case 5:
                    strG2 = p304oe.b.g(parcel, i10);
                    break;
                case 6:
                    strG3 = p304oe.b.g(parcel, i10);
                    break;
                case 7:
                    bundleA = p304oe.b.a(parcel, i10);
                    break;
                case '\b':
                    strG4 = p304oe.b.g(parcel, i10);
                    break;
                default:
                    p304oe.b.u(parcel, i10);
                    break;
            }
        }
        p304oe.b.k(parcel, iV);
        return new C4720x0(jS, jS2, zL, strG, strG2, strG3, bundleA, strG4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C4720x0[] newArray(int i10) {
        return new C4720x0[i10];
    }
}
