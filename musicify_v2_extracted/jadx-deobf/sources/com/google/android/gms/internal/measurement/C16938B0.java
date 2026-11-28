package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p799oe.C21207b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16938B0 implements Parcelable.Creator<C17279x0> {
    @Override // android.os.Parcelable.Creator
    public final C17279x0 createFromParcel(Parcel parcel) {
        int iM28006v = C21207b.m28006v(parcel);
        long jM28003s = 0;
        long jM28003s2 = 0;
        boolean zM27996l = false;
        String strM27991g = null;
        String strM27991g2 = null;
        String strM27991g3 = null;
        Bundle bundleM27985a = null;
        String strM27991g4 = null;
        while (parcel.dataPosition() < iM28006v) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    jM28003s = C21207b.m28003s(parcel, i10);
                    break;
                case 2:
                    jM28003s2 = C21207b.m28003s(parcel, i10);
                    break;
                case 3:
                    zM27996l = C21207b.m27996l(parcel, i10);
                    break;
                case 4:
                    strM27991g = C21207b.m27991g(parcel, i10);
                    break;
                case 5:
                    strM27991g2 = C21207b.m27991g(parcel, i10);
                    break;
                case 6:
                    strM27991g3 = C21207b.m27991g(parcel, i10);
                    break;
                case 7:
                    bundleM27985a = C21207b.m27985a(parcel, i10);
                    break;
                case '\b':
                    strM27991g4 = C21207b.m27991g(parcel, i10);
                    break;
                default:
                    C21207b.m28005u(parcel, i10);
                    break;
            }
        }
        C21207b.m27995k(parcel, iM28006v);
        return new C17279x0(jM28003s, jM28003s2, zM27996l, strM27991g, strM27991g2, strM27991g3, bundleM27985a, strM27991g4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C17279x0[] newArray(int i10) {
        return new C17279x0[i10];
    }
}
